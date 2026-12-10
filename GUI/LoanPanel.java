package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 도서 번호와 학번을 입력받아 대출을 처리하는 패널
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class LoanPanel extends JPanel implements ActionListener
{
    private NewLibMS lib;
    private JTextField bookIDField;
    private JTextField userIDField;
    private JLabel loanCountLabel;
    private JLabel resultLabel;
    private JButton loanButton; 

    /**
     * LoanPanel 클래스의 객체 생성자.
     *
     * @param  lib  도서 대출을 처리하는 도서관 관리 시스템
     */
    public LoanPanel(NewLibMS lib)
    {
        this.lib = lib;
        setLayout(null);
        setBackground(new Color(198, 198, 198)); //11장 52쪽 예제11-15

        JLabel userIDLabel = new JLabel("학번");
        userIDLabel.setLocation(89, 90);
        userIDLabel.setSize(404, 25);
        add(userIDLabel);

        userIDField = new JTextField();
        userIDField.setLocation(89, 120);
        userIDField.setSize(404, 69);
        userIDField.setBackground(new Color(239, 242, 247));
        add(userIDField);

        JLabel bookIDLabel = new JLabel("책 번호");
        bookIDLabel.setLocation(88, 210);
        bookIDLabel.setSize(404, 25);
        add(bookIDLabel);

        bookIDField = new JTextField();
        bookIDField.setLocation(88, 240);
        bookIDField.setSize(404, 69);
        bookIDField.setBackground(new Color(239, 242, 247));
        add(bookIDField);

        loanCountLabel = new JLabel("현재 대출 권수 -/3");
        loanCountLabel.setLocation(88, 350);
        loanCountLabel.setSize(292, 24);
        add(loanCountLabel);

        resultLabel = new JLabel("");
        resultLabel.setLocation(88, 380);
        resultLabel.setSize(292, 24);
        add(resultLabel);

        loanButton = new JButton("대출");
        loanButton.setLocation(390, 345);
        loanButton.setSize(102, 58);
        loanButton.setBackground(new Color(198, 209, 231));
        add(loanButton);

        loanButton.addActionListener(this);
    }
    
    /**
     * 대출 화면을 다시 열 때 입력란과 결과를 초기화한다.
     */
    public void reset()
    {
        bookIDField.setText("");
        userIDField.setText("");
        loanCountLabel.setText("현재 대출 권수 -/3");
        resultLabel.setText("");
    }

    /**
     * 대출 버튼을 누르면 입력한 정보로 대출을 요청한다.
     *
     * @param  e  대출 버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == loanButton) {
            String bookID = bookIDField.getText();
            String userID = userIDField.getText();

            if (bookID.equals("") || userID.equals("")) {
                resultLabel.setText("책 번호와 학번을 모두 입력하세요.");
                return;
            }

            loanCountLabel.setText(lib.borrowBook(bookID, userID));
        }
    }
}