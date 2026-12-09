package Info;

/**
 * 책의 
 *
 * @author (작성자 이름)
 * @version (2026.12.09)
 */
public class Book implements Comparable<Book>
{
    private String bookID;
    private String title;
    private String author;  
    private Loan currentLoan;//현재 대출 정보 

    /**
     * Book 클래스의 객체 생성자
     */
    public Book(String bookID, String title, String author, Loan currentLoan)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.currentLoan = currentLoan;
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public Loan getCurrentLoan()
    {
        return currentLoan;
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void display()
    {
        //
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */ 
    public void unlinkLoan()
    {
        this.currentLoan = null;   
    } 
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */ 
    public void linkLoan(Loan loan)
    {
        this.currentLoan = loan;       
    }
    
    public int compareTo(Book other)
    {
        return bookID.compareTo(other.bookID);
    }
}