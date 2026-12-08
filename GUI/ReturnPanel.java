package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 반납 패널에 대한 필드와 메소드가 정의되어 있는 클래스
 *
 * @author (2023320012 강성하,2023320,2022320,2022320)
 * @version (2026/12/08)
 */
public class ReturnPanel extends JPanel implements ActionListener
{
    private MyFrame frame;       

    private JTextField bookIDField;
    private JButton returnButton;
    private JButton menuButton;
    private JLabel resultLabel;
    /**
     * ReturnPanel 클래스의 객체 생성자
     */
    public ReturnPanel(MyFrame frame, NewLibMS lib)
    {
        this.frame = frame;
        this.lib = lib;

        setLayout(new GridLayout(4, 1, 10, 10));

        bookIDField = new JTextField();
        returnButton = new JButton("반납");
        menuButton = new JButton("메뉴로");
        resultLabel = new JLabel("", SwingConstants.CENTER);

        add(new JLabel("반납할 도서 ID"));
        add(bookIDField);
        add(returnButton);
        add(resultLabel);
        add(menuButton);

        returnButton.addActionListener(this);
        menuButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == returnButton) {
            String id = bookIDField.getText();
            resultLabel.setText(lib.returnBook(id));
            bookIDField.setText("");
        } else if (e.getSource() == menuButton) {
            resultLabel.setText("");
            frame.showMenuPanel();
        }
    }
}