package GUI;
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;
import App.NewLibMS;

/**
 * 등록 패널에 대한 필드와 메소드가 정의되어 있는 클래스 (사용자 등록, 책 등록)
 *
 * @author (2023320012 강성하,2023320,2022320,2022320)
 * @version (2026/12/08)
 */
public class RegisterPanel extends JPanel implements ActionListener
{
    private NewLibMS lib;

    private JTextField userIDField;
    private JTextField nameField;
    private JButton userRegisterButton;

    private JTextField bookIDField;
    private JTextField titleField;
    private JTextField authorField;
    private JButton bookRegisterButton;

    private JLabel resultLabel;

    /**
     * RegisterPanel 클래스의 객체 생성자
     */
    public RegisterPanel(NewLibMS lib){
        this.lib = lib;

        setLayout(new GridLayout(2, 1, 10, 10));
        userIDField = new JTextField();
        nameField = new JTextField();
        userRegisterButton = new JButton("사용자 등록");
        bookIDField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        bookRegisterButton = new JButton("책 등록");
        resultLabel = new JLabel("");

        JPanel inputPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        inputPanel.add(new JLabel("사용자 등록"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel("책 등록"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(userIDField);
        inputPanel.add(new JLabel("사용자 ID"));
        inputPanel.add(bookIDField);
        inputPanel.add(new JLabel("도서 ID"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("이름"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("제목"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));
        inputPanel.add(authorField);
        inputPanel.add(new JLabel("저자"));
        inputPanel.add(userRegisterButton);
        inputPanel.add(new JLabel(""));
        inputPanel.add(bookRegisterButton);
        inputPanel.add(new JLabel(""));

        add(inputPanel);
        add(resultLabel);

        userRegisterButton.addActionListener(this);
        bookRegisterButton.addActionListener(this);
    }

    /**
     * action이벤트가 발생했을때 동작을 정의하는 ActionListener 인터페이스의 추상메소드
     *
     * @param  e:이벤트가 발생했을때 생성되는 ActionEvent타입의 이벤트 객체
     * 
     */
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == userRegisterButton){
            String id = userIDField.getText();
            String name = nameField.getText();
            resultLabel.setText(lib.registerNewBorrower(id, name));
            userIDField.setText("");
            nameField.setText("");
        } else if(e.getSource() == bookRegisterButton){
            String id = bookIDField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            resultLabel.setText(lib.registerNewBook(id, title, author));
            bookIDField.setText("");
            titleField.setText("");
            authorField.setText("");
        }
    }
}