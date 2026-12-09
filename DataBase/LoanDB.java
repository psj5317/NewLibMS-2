package DataBase;
import java.util.*;
import Info.*;
/**
 * 대출 데이터를 관리하는 LoanDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌)
 * @version (2026.12.09)
 */
public class LoanDB
{
    private ArrayList<Loan> loanDB;

    /**
     * LoanDB 클래스의 객체 생성자.
     */
    public LoanDB()
    {
        loanDB = new ArrayList<Loan>();
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void save(Loan loan)
    {
        loanDB.add(loan);
    }
}

