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

    private JTextField bookIDField;
    private JTextField titleField;
    private JTextField authorField; 
    private JButton bookRegisterButton; 

    private JTextField userIDField;
    private JTextField nameField;
    private JButton userRegisterButton;

    private JLabel resultLabel;

    /**
     * RegisterPanel 클래스의 객체 생성자
     */
    public RegisterPanel(NewLibMS lib){ 
        this.lib = lib;
        setLayout(new BorderLayout(10, 10));

        // 도서 등록 탭 
        bookIDField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        bookRegisterButton = new JButton("도서 등록");

        JPanel bookPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        bookPanel.add(new JLabel("도서 ID"));
        bookPanel.add(bookIDField);
        bookPanel.add(new JLabel("제목"));
        bookPanel.add(titleField);
        bookPanel.add(new JLabel("저자"));
        bookPanel.add(authorField);
        bookPanel.add(bookRegisterButton);

        // 회원 등록 탭 
        userIDField = new JTextField();
        nameField = new JTextField();
        userRegisterButton = new JButton("사용자 등록");

        JPanel userPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        userPanel.add(new JLabel("사용자 ID"));
        userPanel.add(userIDField);
        userPanel.add(new JLabel("이름"));
        userPanel.add(nameField);
        userPanel.add(userRegisterButton);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("도서 등록", bookPanel);
        tabs.addTab("사용자 등록", userPanel);

        resultLabel = new JLabel("", SwingConstants.CENTER);

        add(tabs, BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);

        bookRegisterButton.addActionListener(this);
        userRegisterButton.addActionListener(this);
    }


    /**
     * action이벤트가 발생했을때 동작을 정의하는 ActionListener 인터페이스의 추상메소드
     *
     * @param  e:이벤트가 발생했을때 생성되는 ActionEvent타입의 이벤트 객체
     * 
     */
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == bookRegisterButton){
            String id = bookIDField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            resultLabel.setText(lib.registerNewBook(id, title, author));
            bookIDField.setText("");
            titleField.setText("");
            authorField.setText("");
        } else if(e.getSource() == userRegisterButton){
            String id = userIDField.getText();
            String name = nameField.getText();
            resultLabel.setText(lib.registerNewBorrower(id, name));
            userIDField.setText("");
            nameField.setText("");
        }
    }