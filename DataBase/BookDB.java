package DataBase;
import java.util.*;
import Info.*;
/**
 * 책 데이터를 관리하는 BookDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class BookDB//TreeSet사용위해 Comparable 인터페이스 구현 
{
    private TreeSet<Book> bookDB;

    /**
     * BookDB 클래스의 객체 생성자
     */
    public BookDB()
    {
        bookDB = new TreeSet<Book>();
    }

    /**
     * 책 ID로 책을 찾음
     *
     * @param bookID 
     * @return 찾은 책, 없으면 null
     */
    public Book search(String bookID)
    {
        for (Book book : bookDB)
        {
            if (book.getBookID().equals(bookID))
                return book;
        }
        return null;
    } 

    /**
     * 새 도서에 부여할 ID를 발급한다. (B00001, B00002, ...)
     *
     * @return    새로 발급한 도서 ID
     */
    public String generateBookID()
    {
        return String.format("B%05d", bookDB.size() + 1);
    }

    /**
     * 책을 저장한다
     *
     * @param  book  저장할 책
     */
    public void save(Book book)
    {
        bookDB.add(book);
    }

    /**
     * 대출 상태에 따라 도서 목록을 만든다.
     *
     * @param  onLoan  대출 중인 목록이면 true, 대출 가능 목록이면 false
     * @return 선택한 상태의 도서 목록
     */
    public String display(boolean onLoan)
    {
        String result = "";

        for (Book book : bookDB) {
            Loan loan = book.getCurrentLoan();
            if ((loan != null) == onLoan) {
                result = result + "책번호 : " + book.getBookID()
                + " / 도서 : " + book.getTitle()
                + " / 저자 : " + book.getAuthor();

                if (loan != null) {
                    result = result + " / 반납예정일 : " + loan.getDueDate();
                }

                result = result + "\n";
            }
        }

        if (result.equals("")) {
            if (onLoan) {
                return "현재 대출 중인 책이 없습니다.";
            } else {
                return "현재 대출 가능한 책이 없습니다.";
            }
        }
        return result;
    }

}