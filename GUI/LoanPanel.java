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
    private JTextField userIDField;
    private JTextField bookIDField;
    private JLabel countLabel;
    private JButton loanButton;
    private JLabel infoLabel;

    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(NewLibMS lib){
        this.lib = lib;

        setLayout(new GridLayout(2, 1, 10, 10));
        userIDField = new JTextField();
        bookIDField = new JTextField();
        countLabel = new JLabel("대출건수 -/3");
        loanButton = new JButton("대출");
        infoLabel = new JLabel("");

        JPanel inputPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        inputPanel.add(userIDField);
        inputPanel.add(new JLabel("학번"));
        inputPanel.add(countLabel);
        inputPanel.add(bookIDField);
        inputPanel.add(new JLabel("책번호"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));
        inputPanel.add(loanButton);

        add(inputPanel);
        add(infoLabel);

        userIDField.addActionListener(this);
        bookIDField.addActionListener(this);
        loanButton.addActionListener(this);
    }

    /**
     * 화면이 열릴 때 입력칸과 표시 내용을 비우는 메소드
     */
    public void reset(){
        userIDField.setText("");
        bookIDField.setText("");
        countLabel.setText("대출건수 -/3");
        infoLabel.setText("");
    }

    /**
     * action이벤트가 발생했을때 동작을 정의하는 ActionListener 인터페이스의 추상메소드
     * 
     *
     * @param  e:이벤트가 발생했을때 생성되는 ActionEvent타입의 이벤트 객체
     * 
     */
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == userIDField){
            countLabel.setText(lib.getUserLoanInfo(userIDField.getText()));
        } else if(e.getSource() == bookIDField){
            infoLabel.setText(lib.getBookInfo(bookIDField.getText()));
        } else if(e.getSource() == loanButton){
            String bookID = bookIDField.getText();
            String userID = userIDField.getText();
            infoLabel.setText(lib.borrowBook(bookID, userID));
            countLabel.setText(lib.getUserLoanInfo(userID));
            bookIDField.setText("");
        }
    }
}