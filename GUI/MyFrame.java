package GUI;
import javax.swing.*; 
import App.NewLibMS;
import java.awt.*; 
import java.awt.event.*;


/**
 * MyFrame 클래스의 설명을 작성하세요.
 *
 * @author (2023320012 강성하,2023320010 박성준,2022320,2022320)
 * @version (2026/12/07)
 */
public class MyFrame extends JFrame implements ActionListener //리스너 겸용방식 
{
    private CardLayout cards;  
    private JPanel cardPanel; 
    private JPanel menuPanel; 
    
    private JButton BorrowButton;
    private JButton ReturnButton;
    private JButton RegisterButton;
    private JButton LoanViewButton;
    private JButton RecordButton;

    private LoanPanel loanPanel;
    private RegisterPanel registerPanel;
    private LoanViewPanel loanViewPanel;
    private RecordPanel recordPanel;
    
    

    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {
        this.setTitle("NewLibMS"); 
        this.setSize(290,400);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);   
        JPanel menuPanel = new JPanel(new GridLayout(3,2,15,15));
        JButton BorrowButton = new JButton("대출");
        JButton ReturnButton  = new JButton("반납");
        JButton RegisterButton  = new JButton("등록");
        JButton LoanViewButton  = new JButton("대출현황 조회");
        JButton RecordButton  = new JButton("기록"); 
        
        menuPanel.add(BorrowButton); 
        menuPanel.add(ReturnButton); 
        menuPanel.add(RegisterButton); 
        menuPanel.add(LoanViewButton); 
        menuPanel.add(RecordButton); 
        
        LoanPanel loanPanel = new LoanPanel(); 
        RegisterPanel registerPanel = new RegisterPanel(); 
        LoanViewPanel loanviwePanel = new LoanViewPanel(); 
        RecordPanel recordPanel = new RecordPanel(); 
        
        
        
        
        
        
        
        
        
        
        
    
        
        
        
        
        
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void ActionPerformed(ActionEvent e)
    {
        
    }
}