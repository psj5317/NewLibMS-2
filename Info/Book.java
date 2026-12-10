package Info;

/**
 * 책 객체를 관리하는 Book 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class Book implements Comparable<Book> //TreeSet사용위해 Comparable 인터페이스 구현
{
    private String bookID;
    private String title;
    private String author;  
    private Loan currentLoan;//현재 대출 정보 

    /**
     * Book 생성자
     *
     * @param bookID 도서관에서 부여한 고유 책 ID
     * @param title 책 제목
     * @param author 책 저자
     */
    public Book(String bookID, String title, String author)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.currentLoan = null;
    }

    /**
     * 반납 시 이 책과 대출 기록의 연결을 해제
     * 
     */ 
    public void unlinkLoan()
    {
        this.currentLoan = null;   
    } 

    /**
     * 이 책을 대출 기록과 연결
     * 
     * @param  loan  연결할 대출 기록
     */ 
    public void linkLoan(Loan loan)
    {
        this.currentLoan = loan;       
    }

    /**
     * 책 정보(ID, 제목, 저자)를 화면에 출력
     * 
     */
    public void display()
    {
        System.out.printf(bookID, title, author);//원하는 출력 결과에 맞게 바꿔주세요
    }

    /**
     * 책 ID를 기준으로 다른 책과 순서를 비교
     *
     * @param  other  비교할 책
     * @return    이 책 앞이면 음수, 같으면 0, 뒤면 양수
     */
    public int compareTo(Book other)
    {
        return bookID.compareTo(other.bookID);
    }

    /**
     * 책 ID 반환
     *
     * @return 책 ID
     */
    public String getBookID()
    {
        return bookID;
    }

    /**
     * 현재 진행중인 대출 기록을 반환
     *
     * @return    현재 대출 기록, 대출중이 아닐 시 null
     */
    public Loan getCurrentLoan()
    {
        return currentLoan;
    }

    /**
     * 도서 제목을 반환한다.
     *
     * @return 도서 제목
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * 도서 저자를 반환한다.
     *
     * @return 도서 저자
     */
    public String getAuthor()
    {
        return author;
    }
}