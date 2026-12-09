package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * MenuPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MenuPanel
{
    private JButton BorrowButton;
    private JButton ReturnButton;
    private JButton RegisterButton;
    private JButton LoanViewButton;
    private JButton RecordButton;

    /**
     * MenuPanel 클래스의 객체 생성자
     */
    public MenuPanel(MyFrame myFrame){       
        this.frame = frame; 
        
        setLayout(new GridLayout(3,2,15,15));   
        
        BorrowButton = new JButton("대출"); //버튼 객체 생성 
        ReturnButton  = new JButton("반납");
        RegisterButton  = new JButton("등록");
        LoanViewButton  = new JButton("대출현황 조회");
        RecordButton  = new JButton("기록"); 

        add(BorrowButton); //메뉴 패널에 각 버튼 부착 
        add(new JLabel(""));
        add(ReturnButton); 
        add(RegisterButton); 
        add(LoanViewButton); 
        add(RecordButton);  

        BorrowButton.addActionListener(this);
        ReturnButton.addActionListener(this);
        RegisterButton.addActionListener(this);
        LoanViewButton.addActionListener(this);
        RecordButton.addActionListener(this); 
        
        
        
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
         Object src = e.getSource(); 
        if (src == BorrowButton) {
            myFrame.showLoanPanel();
        } else if (src == ReturnButton) {
            myFrame.showReturnPanel();
        } else if (src == RegisterButton) {
            myFrame.showRegisterPanel();
        } else if (src == LoanViewButton) {
            myFrame.showLoanViewPanel();
        } else if (src == RecordButton) {
            myFrame.showRecordPanel();
        }
    }
}