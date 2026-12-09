package DataBase;
import java.util.*;
import Info.*;
/**
 * 책 데이터를 관리하는 BookDB 클래스
 *
 * @author (2022320010 임연택)
 * @version (2026.12.09)
 */
public class BookDB//TreeSet사용위해 Comparable 인터페이스 구현 
{
    private TreeSet<Book> bookDB = new TreeSet<>();

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void generateBookID()
    {
        //
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void save(Book book)
    {
        bookDB.add(book);
    }

}