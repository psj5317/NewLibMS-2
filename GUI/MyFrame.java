package GUI;
import javax.swing.*;

/**
 * MyFrame 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyFrame extends JFrame
{
    private NewLibMS lib; 
    

    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame(NewLibMS lib)
    {
        this.lib = lib; 
        this.setTitle("NewLibMS"); 
        this.setSize(290,400);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
        setVisible(true);
        
        
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public int sampleMethod(int y)
    {
        // 여기에 코드를 작성하세요.
        return x + y;
    }
}