package Info;
import java.util.*;

/**
 * 이용자 객체를 관리하는User 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class User
{
    private String userID;
    private String name;
    private List<Loan> loanDB;

    /**
     * User 클래스의 객체 생성자
     * 
     * @param  userID  고유 사용자 ID(학번)
     * @param  name    이용자 이름
     */
    public User(String userID, String name)
    {
        this.userID = userID;
        this.name = name;   
        this.loanDB = new ArrayList<>();
    }

    /**
     * 이용자 정보(ID, 이름)를 화면에 출력
     * 
     */
    public void display()
    {
        System.out.printf(userID, name);//원하는 출력 결과에 맞게 바꿔주세요
    }   

    /**
     * 반납 시 이 이용자와 대출 기록의 연결을 해제
     *
     * @param  loan  연결을 해제할 대출 기록
     */
    public void unlinkLoan(Loan loan)
    {
        loanDB.remove(loan);
    } 

    /**
     * 이 이용자를 대출 기록과 연결
     *
     * @param  loan  연결할 대출 기록
     */
    public void linkLoan(Loan loan)
    {
        loanDB.add(loan);
    }

    /**
     * 이용자 ID를 반환
     *
     * @return    이용자 ID
     */
    public String getUserID()
    {
        return userID;
    }

    /**
     * 현재 대출 중인 책의 수를 반환
     *
     * @return    현재 대출 권수
     */
    public int getLoanCount()
    {  
        return loanDB.size();
    } 

    /**
     * 이용자가 현재 대출 중인 책 목록을 반환
     *
     * @return 현재 대출 목록
     */
    public List<Loan> getLoans()
    {
        // 7장 58쪽: List<Integer> 선언 방식
        return loanDB;
    }
}
