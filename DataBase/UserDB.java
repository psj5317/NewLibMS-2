package DataBase;
import java.util.*;
import Info.*;
/**
 * 사용자 데이터를 관리하는 UserDB 클래스
 *
 * @author (2022320010 임연택)
 * @version (2026.12.09)
 */
public class UserDB
{
    // key: userID
    private HashMap<String, User> userDB = new HashMap<>();

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public User search(String userID)
    {
        return userDB.get(userID);
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void save(User user)
    {
        userDB.put(user.getUserID(), user);
    }
}