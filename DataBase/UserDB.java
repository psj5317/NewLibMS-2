package DataBase;
import java.util.*;
import Info.*;
/**
 * 사용자 데이터를 관리하는 UserDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class UserDB
{
    // key: userID
    private HashMap<String, User> userDB;

    /**
     * UserDB 클래스의 객체 생성자
     */
    public UserDB()
    {
        userDB = new HashMap<String, User>();
    }

    /**
     * 학번으로 이용자를 찾음
     *
     * @param userID 찾을 이용자의 학번
     * @return 찾은 이용자, 없으면 null
     */
    public User search(String userID)
    {
        return userDB.get(userID);
    }

    /**
     * 이용자 ID로 이용자를 찾는다.
     *
     * @param     userID  찾을 이용자 ID
     * @return    찾은 이용자, 없으면 null
     */
    public void save(User user)
    {
        userDB.put(user.getUserID(), user);
    }
}