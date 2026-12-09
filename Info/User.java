package Info;
import java.util.*;

/**
 * 이용자 객체를 관리하는User 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌)
 * @version (2026.12.09)
 */
public class User
{
    private String userID;
    private String name;
    private List<Loan> loanDB;
    
    /**
     * User 클래스의 객체 생성자
     */
    public User(String userID, String name)
    {
        this.userID = userID;
        this.name = name;   
        this.loanDB = new ArrayList<>();
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public int getLoanCount()
    {  
        return loanDB.size();
    } 

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
    public void unlinkLoan(Loan loan)
    {
       loanDB.remove(loan);
    } 
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */ 
    public void linkLoan(Loan loan)
    {
        loanDB.add(loan);
    }
    
    public String getUserID()
    {
        return userID;
    }
}
