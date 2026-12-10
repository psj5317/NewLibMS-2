package DataBase;
import java.util.*;
import Info.*;
/**
 * 대출 데이터를 관리하는 LoanDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class LoanDB
{
    private ArrayList<Loan> loanDB;

    /**
     * LoanDB 클래스의 객체 생성자
     */
    public LoanDB()
    {
        loanDB = new ArrayList<Loan>();
    }
    
    /**
     * 대출 기록을 저장
     *
     * @param  loan  저장할 대출 기록
     */
    public void save(Loan loan)
    {
        loanDB.add(loan);
    }
}

