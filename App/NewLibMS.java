package App;

import java.time.LocalDate;
import DataBase.*;
import Info.*;
import java.util.List;

/**
 * 도서와 이용자의 등록, 대출과 반납, 대출 현황과 기록 조회를 처리하는 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class NewLibMS{
    private BookDB bookDB;
    private UserDB userDB;
    private LoanDB loanDB;

    /**
     * NewLibMS 클래스의 객체 생성자.
     */
    public NewLibMS()
    {
        bookDB = new BookDB();
        userDB = new UserDB();
        loanDB = new LoanDB();
    }

    /**
     * 책 한 권을 대출한다.
     *
     * @param  bookID  대출할 도서의 ISBN
     * @param  userID  이용자의 학번
     * @return 대출 성공 또는 실패를 알리는 메시지
     */
    public String borrowBook(String bookID, String userID)
    {
        Book book = bookDB.search(bookID);
        User user = userDB.search(userID);

        if (book == null) {
            return "등록되지 않은 도서입니다.";
        }

        if (user == null) {
            return "등록되지 않은 이용자입니다.";
        }

        Loan currentLoan = book.getCurrentLoan();
        int loanCount = user.getLoanCount();

        if (currentLoan != null && loanCount >= 3) {
            return "이미 대출 중인 책이며 이용자의 대출 한도에 도달했습니다.";
        } else if (currentLoan != null) {
            return "이미 대출 중인 책입니다.";
        } else if (loanCount >= 3) {
            return "이용자의 대출 한도에 도달했습니다.";
        }

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14);
        Loan loan = new Loan(user, book, borrowDate, dueDate, null);

        book.linkLoan(loan);
        user.linkLoan(loan);
        loanDB.save(loan);

        return "현재 대출 권수 " + user.getLoanCount() + "/" + 3 + "\n반납 예정일: " + dueDate;
    }

    /**
     * 새 도서를 등록한다.
     *
     * @param  bookID  등록할 도서의 ISBN
     * @param  title   도서 제목
     * @param  author  도서 저자
     * @return 도서 등록 성공 또는 실패를 알리는 메시지
     */
    public String registerNewBook(String bookID, String title, String author)
    {
        if (bookID.trim().isEmpty() || title.trim().isEmpty()
        || author.trim().isEmpty()) {
            return "도서 ID, 제목, 저자를 모두 입력하세요.";
        }

        if (bookDB.search(bookID) != null) {
            return "이미 등록된 도서입니다.";
        }

        bookDB.save(new Book(bookID, title, author));
        return "도서 등록이 완료되었습니다.";
    }

    /**
     * 새 이용자를 등록한다.
     *
     * @param  userID  등록할 이용자의 학번
     * @param  name    이용자의 이름
     * @return 이용자 등록 성공 또는 실패를 알리는 메시지
     */
    public String registerNewBorrower(String userID, String name)
    {
        if (userID.trim().isEmpty() || name.trim().isEmpty()) {
            return "이용자 ID와 이름을 모두 입력하세요.";
        }

        if (userDB.search(userID) != null) {
            return "이미 등록된 이용자입니다.";
        }

        userDB.save(new User(userID, name));
        return "이용자 등록이 완료되었습니다.";
    }

    /**
     * 대출 중인 도서를 반납한다.
     *
     * @param  bookID  반납할 도서의 ISBN
     * @return 반납 성공 또는 실패를 알리는 메시지
     */
    public String returnBook(String bookID)
    {
        Book book = bookDB.search(bookID);

        if (book == null) {
            return "등록되지 않은 도서입니다.";
        }

        Loan loan = book.getCurrentLoan();

        if (loan == null) {
            return "대출 중인 도서가 아닙니다.";
        }

        loan.setReturnDate(LocalDate.now());
        loan.getBorrower().unlinkLoan(loan);
        book.unlinkLoan();

        return "반납이 완료되었습니다.";
    }

    /**
     * 대출 가능한 도서 목록을 조회한다.
     *
     * @return 대출 가능한 도서 목록
     */
    public String displayBooksForLoan()
    {
        return bookDB.display(false);
    }

    /**
     * 대출 중인 도서 목록을 조회한다.
     *
     * @return 대출 중인 도서 목록과 반납 예정일
     */
    public String displayBooksOnLoan()
    {
        return bookDB.display(true);
    }

    /**
     * 이용자의 대출 목록을 조회하거나 선택한 책을 연장한다.
     *
     * @param  userID  이용자 학번
     * @param  bookID  연장할 책 번호, 목록 조회이면 null
     * @param  list    조회 결과를 넣을 목록, 연장할 때는 null
     * @return 목록 조회 성공 시 빈 문자열, 그 외에는 처리 결과 메시지
     */
    public String extendLoan(String userID, String bookID, List<Loan> list)
    {
        // PBL NewLibMS.borrowBook(): UserDB에서 학번 검색
        User user = userDB.search(userID);

        if (user == null) {
            return "등록되지 않은 이용자입니다.";
        }

        if (user.getLoanCount() == 0) {
            return "현재 대출 중인 도서가 없습니다.";
        }

        // 7장_Revision.pdf 58쪽: List 타입 사용
        // PBL BookDB.search(): 향상된 for문으로 목록 순회
        for (Loan loan : user.getLoans()) {
            if (bookID == null) {
                list.add(loan); // 7장_Revision.pdf 26~27쪽: add()로 항목 추가
            } else if (loan.getBook().getBookID().equals(bookID)) {
                // 6장.pdf 28쪽: equals()로 책 번호 문자열 비교
                loan.extendDueDate(7);
                return "연장 완료. 반납 예정일: " + loan.getDueDate();
            }
        }
        return "";
    }
}