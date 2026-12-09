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
    private JPanel topPanel;

    private LoanPanel loanPanel;
    private RegisterPanel registerPanel;
    private LoanViewPanel loanViewPanel;
    private RecordPanel recordPanel; 
    private ReturnPanel returnPanel;  

    private NewLibMS lib;

    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame(NewLibMS lib)
    {
        this.lib = lib;
        this.setTitle("NewLibMS"); 
        this.setSize(400,450);   
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);  

        menuPanel = new MenuPanel(this);
        loanPanel = new LoanPanel(this,lib);
        returnPanel = new ReturnPanel(this.lib);
        registerPanel = new RegisterPanel(this.lib);
        loanViewPanel = new LoanViewPanel(this.lib);
        recordPanel = new RecordPanel(this.lib);
        
        cards = new CardLayout();
        cardPanel = new JPanel(cards);   

        cardPanel.add(menuPanel,"menu");//카드패널에 각 패널 부착 
        cardPanel.add(loanPanel,"loan");  
        cardPanel.add(returnPanel,"return");
        cardPanel.add(registerPanel,"register"); 
        cardPanel.add(loanViewPanel,"loanview"); 
        cardPanel.add(recordPanel,"record");   

        this.add(cardPanel);
        this.setVisible(true);
    }

    /**
     * homeButton을 누르는 이벤트가 발생하면 메뉴패널을 보여주는 메소드 
     *
     * @param  e:이벤트가 발생했을때 생성되는 이벤트 객체
     * 
     */
    public void actionPerformed(ActionEvent e){
        Object src = e.getSource(); 
        if (src == homeButton) {
            showMenuPanel();
        }
    } 

    /**
     * 메뉴패널을 보여주는 메소드 
     *
     * 
     * 
     */
    public void showMenuPanel()
    {
        cards.show(menuPanel,"menu");
        topPanel.setVisible(false); //메뉴패널에서 "뒤로"버튼은 안보여야함
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showLoanPanel()
    {
        loanPanel.reset(); 
        card.show(cardPanel,"loan"); 
        topPanel.setVisible(true);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * 
     * 
     */
    public void showReturnPanel()
    {
        returnPanel.reset();
        cards.show(cardPanel,"return");
        topPanel.setVisible(true);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showRegisterPanel()
    {
        cards.show(cardPanel,"register");
        topPanel.setVisible(true);
    } 

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showLoanViewPanel()
    {
        loanViewPanel.refresh();
        cards.show(cardPanel,"loanview");
        topPanel.setVisible(true);
    }  

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showRecordPanel()
    {
        recordPanel.refresh();
        cards.show(cardPanel,"record");
        topPanel.setVisible(true);
    }


}