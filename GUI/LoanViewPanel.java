package GUI; 
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;
import App.NewLibMS;


/**
 * LoanViewPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class LoanViewPanel
{
    private NewLibMS lib; 
    private JButton forLoanButton; 
    private JButton onLoanButton; 
    private JTextArea listArea;

    /**
     * LoanViewPanel 클래스의 객체 생성자
     */
    public LoanViewPanel(NewLibMS lib)
    {
        this.lib = lib; 
        
        setLayout(new GridLayout(2, 1, 10, 10));
        forLoanButton = new JButton("대출 가능 도서");
        onLoanButton = new JButton("대출 중 도서");
        listArea = new JTextArea();
        listArea.setEditable(false);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        buttonPanel.add(forLoanButton);
        buttonPanel.add(onLoanButton);

        add(buttonPanel);
        add(new JScrollPane(listArea));

        forLoanButton.addActionListener(this);
        onLoanButton.addActionListener(this);
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e){ 
             if(e.getSource() == forLoanButton){
            listArea.setText(lib.displayBooksForLoan());
        } else if(e.getSource() == onLoanButton){
            listArea.setText(lib.displayBooksOnLoan());
        }
    }
}