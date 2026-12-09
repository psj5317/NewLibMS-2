package DataBase;
import java.util.*;
import Info.*;
/**
 * 사용자 데이터를 관리하는 UserDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌)
 * @version (2026.12.09)
 */
public class UserDB
{
    // key: userID
    private HashMap<String, User> userDB;

    /**
     * UserDB 클래스의 객체 생성자.
     */
    public UserDB()
    {
        userDB = new HashMap<String, User>();
    }
    /**
     * 학번으로 이용자를 찾는다.
     *
     * @param userID 찾을 이용자의 학번
     * @return 찾은 이용자, 없으면 null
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