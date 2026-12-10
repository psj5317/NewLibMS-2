package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 도서 번호를 입력받아 반납을 처리하는 패널
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class ReturnPanel extends JPanel implements ActionListener
{
    private NewLibMS lib;
    private JTextField bookIDField;
    private JButton returnButton;
    private JLabel resultLabel;

    /**
     * ReturnPanel 클래스의 객체 생성자.
     *
     */
    public ReturnPanel(NewLibMS lib)
    {
        this.lib = lib;
        setLayout(null);
        setBackground(new Color(198, 198, 198));

        JLabel bookIDLabel = new JLabel("책 번호");
        bookIDLabel.setLocation(76, 135);
        bookIDLabel.setSize(421, 25);
        add(bookIDLabel);

        bookIDField = new JTextField();
        bookIDField.setLocation(76, 182);
        bookIDField.setSize(421, 72);
        bookIDField.setBackground(new Color(239, 242, 247));
        add(bookIDField);

        returnButton = new JButton("반납");
        returnButton.setLocation(235, 282);
        returnButton.setSize(106, 60);
        returnButton.setBackground(new Color(198, 209, 231));
        add(returnButton);

        resultLabel = new JLabel("");
        resultLabel.setLocation(76, 353);
        resultLabel.setSize(421, 25);
        add(resultLabel);

        returnButton.addActionListener(this);
    }

    /**
     * 반납 화면의 입력란과 결과 문구 초기화
     */
    public void reset()
    {
        bookIDField.setText("");
        resultLabel.setText("");
    }

    /**
     * 입력한 도서 번호로 반납을 요청한다.
     *
     * @param  e  반납 버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == returnButton) {
            String bookID = bookIDField.getText();
            resultLabel.setText(lib.returnBook(bookID));
            bookIDField.setText("");
        }
    }
}