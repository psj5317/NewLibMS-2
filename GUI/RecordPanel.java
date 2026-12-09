package GUI;
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;
import App.NewLibMS;

/**
 * RecordPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class RecordPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    private NewLibMS lib;
    private JButton homeButton;
    private JTextArea recordArea;

    /**
     * RecordPanel 클래스의 객체 생성자
     */
    public RecordPanel(MyFrame myFrame,NewLibMS lib)
    {
        this.lib = lib;

        setLayout(new GridLayout(1, 1));
        recordArea = new JTextArea();
        recordArea.setEditable(false);
        add(recordArea);
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void refresh()
    {
        recordArea.setText(lib.getRecords());
    }
}