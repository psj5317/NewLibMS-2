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
    private NewLibMS lib; 
    private JButton backButton;
    private JTextField bookIDField;
    private JButton returnButton;
    private JLabel infoLabel;
    /**
     * ReturnPanel 클래스의 객체 생성자
     */
    public ReturnPanel(MyFrame frame, NewLibMS lib)
    {
        this.frame = frame;
        this.lib = lib;

        setLayout(new BorderLayout());
        backButton = new JButton("뒤로");
        bookIDField = new JTextField(); 
        returnButton = new JButton("반납"); 
        infoLabel = new JLabel(""); 

        JPanel backPanel = new JPanel(new GridLayout(1, 4)); //뒤로 버튼은 왼쪽 위에만 보이도록 
        backPanel.add(backButton);
        backPanel.add(new JLabel(""));
        backPanel.add(new JLabel(""));
        backPanel.add(new JLabel(""));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(bookIDField);
        inputPanel.add(new JLabel("도서 ID"));

        JPanel contentPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        contentPanel.add(inputPanel);
        contentPanel.add(infoLabel);
        contentPanel.add(returnButton);

        add(backPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);

        backButton.addActionListener(this);
        bookIDField.addActionListener(this);
        returnButton.addActionListener(this);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public voiid reset()
    {
        bookIDField.setText(""); 
        infoLabel.setText("");
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == backButton){
            frame.showMenuPanel();} 
        else if(e.getSource() == bookIDField){
            infoLabel.setText(lib.getBorrowerInfo(bookIDField.getText()));} 
        else if(e.getSource() == returnButton){
            String id = bookIDField.getText(); 
            infoLabel.setText(lib.returnBook(id)); 
            bookIDField.setText("");//책id 텍스트 필드 비우기
        }
    }
}