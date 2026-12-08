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
    private ReturnPanel returnPanel;  
    
    private NewLibMS lib = new NewLibMS();

    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame(NewLibMS lib)
    {
        this.setTitle("NewLibMS"); 
        this.setSize(290,400);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);   
        JPanel menuPanel = new JPanel(new GridLayout(3,2,15,15)); 
        LoanPanel loanPanel = new LoanPanel(); //패널 객체 생성 
        RegisterPanel registerPanel = new RegisterPanel();  
        ReturnPanel returnPanel = new ReturnPanel();
        LoanViewPanel loanviewPanel = new LoanViewPanel(); 
        RecordPanel recordPanel = new RecordPanel(); 

        JButton BorrowButton = new JButton("대출"); //버튼 객체 생성 
        JButton ReturnButton  = new JButton("반납");
        JButton RegisterButton  = new JButton("등록");
        JButton LoanViewButton  = new JButton("대출현황 조회");
        JButton RecordButton  = new JButton("기록"); 

        menuPanel.add(BorrowButton); //메뉴 패널에 각 버튼 부착 
        menuPanel.add(new JLabel(""));
        menuPanel.add(ReturnButton); 
        menuPanel.add(RegisterButton); 
        menuPanel.add(LoanViewButton); 
        menuPanel.add(RecordButton);  
        cards = new CardLayout();
        cardPanel = new JPanel(cards);   
        
        cardPanel.add(menuPanel,"menu");//카드패널에 각 패널 부착 
        cardPanel.add(loanPanel,"loan");  
        cardPanel.add(returnPanel,"return");
        cardPanel.add(registerPanel,"register"); 
        cardPanel.add(loanviewPanel,"loanview"); 
        cardPanel.add(recordPanel,"record");   

        BorrowButton.addActionListener(this);
        ReturnButton.addActionListener(this);
        RegisterButton.addActionListener(this);
        LoanViewButton.addActionListener(this);
        RecordButton.addActionListener(this); 
        
        this.add(cardPanel); 
        this.setVisible(true);
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e){
        Object src = e.getSource(); 
        if (src == BorrowButton) {
            cards.show(cardPanel, "loan");
        } else if (src == ReturnButton) {
            cards.show(cardPanel, "return"); 
        } else if (src == RegisterButton) {
            cards.show(cardPanel, "register");
        } else if (src == LoanViewButton) {
            cards.show(cardPanel, "loanview");
        } else if (src == RecordButton) {
            cards.show(cardPanel, "record");
        }
    } 

    /**
     * 메뉴패널을 보여주는 메소드 
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showMenuPanel()
    {
        cards.show(cardPanel,"menu");
    }

}