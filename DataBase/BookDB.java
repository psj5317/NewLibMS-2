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

}