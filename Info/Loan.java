package Info;
import java.time.LocalDate;
/**
 * 대출 객체를 관리하는 Loan 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class Loan
{
    private User user;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    /**
     * Loan 클래스의 객체 생성자
     *
     * @param user 도서를 대출한 이용자
     * @param book 대출 도서
     * @param borrowDate 대출일
     * @param dueDate 반납 예정일
     */
    public Loan(User user, Book book, LocalDate borrowDate, LocalDate dueDate, LocalDate returnDate)
    {
        this.user = user;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    /**
     * 반납일을 기록
     *
     * @param  today  반납한 날짜
     */
    public void setReturnDate(LocalDate today)
    {
        this.returnDate = today;
    }

    /**
     * 책을 대출한 이용자를 반환
     *
     * @return    대출자
     */
    public User getBorrower()
    {
        return user;
    }

    /**
     * 반납 예정일을 반환
     *
     * @return 반납 예정일
     */
    public LocalDate getDueDate()
    {
        return dueDate;
    }

    /**
     * 대출한 도서를 반환
     *
     * @return 대출한 도서
     */
    public Book getBook()
    {
        return book;
    }

    /**
     * 실제 반납일을 반환
     *
     * @return 실제 반납일, 아직 반납하지 않았으면 null
     */
    public LocalDate getReturnDate()
    {
        return returnDate;
    }

    /**
     * 현재 반납 예정일을 지정한 일수만큼 연장한다.
     *
     * @param  days  추가로 연장할 일수
     */
    public void extendDueDate(int days)
    {
        // PBL App/NewLibMS.java의 borrowBook(): plusDays()로 날짜 계산
        dueDate = dueDate.plusDays(days);
    }
}