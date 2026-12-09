package GUI;
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;
import App.NewLibMS;

/**
 * 대출 패널에 대한 필드와 메소드가 정의되어 있는 클래스
 *
 * @author (2023320012 강성하,2023320,2022320,2022320)
 * @version (2026/12/08)
 */
public class LoanPanel extends JPanel implements ActionListener
{
    private NewLibMS lib;
    private JTextField bookIDField;
    private JTextField userIDField;
    private JButton loanButton;
    private JLabel resultLabel;

    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(NewLibMS lib){
        this.lib = lib;

        setLayout(new GridLayout(6, 1, 10, 10));
        bookIDField = new JTextField();
        userIDField = new JTextField();
        loanButton = new JButton("대출");
        resultLabel = new JLabel("");

        add(new JLabel("대출할 도서 ID"));
        add(bookIDField);
        add(new JLabel("회원 ID"));
        add(userIDField);
        add(loanButton);
        add(resultLabel);

        loanButton.addActionListener(this);
    }

    /**
     * action이벤트가 발생했을때 동작을 정의하는 ActionListener 인터페이스의 추상메소드
     *
     * @param  e:이벤트가 발생했을때 생성되는 ActionEvent타입의 이벤트 객체
     * 
     */
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == loanButton){
            String bookID = bookIDField.getText();
            String userID = userIDField.getText();
            resultLabel.setText(lib.borrowBook(bookID, userID));
            bookIDField.setText("");
            userIDField.setText("");
        }
    }
}