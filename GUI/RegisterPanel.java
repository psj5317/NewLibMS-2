package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 이용자 등록과 책 등록 화면을 구성하는 클래스
 *
 * @author (202230228 이지헌)
 * @version (2026.12.09)
 */
public class RegisterPanel extends JPanel implements ActionListener
{
    private MyFrame myFrame;
    private NewLibMS lib;
     
    // 이용자 등록, 책 등록 선택 화면
    private JPanel userPanel;
    private JPanel bookPanel;
    
    // 이용자 등록 화면
    private JButton userMenuButton;
    private JButton bookMenuButton;
    private JButton userBackButton;
    private JButton bookBackButton;
    private JButton userRegisterButton;
    private JButton bookRegisterButton;
    
    
    // 책 등록 화면
    private JTextField nameField;
    private JTextField userIDField;
    private JTextField bookIDField;
    private JTextField titleField;
    private JTextField authorField;

    private JLabel userResultLabel;
    private JLabel bookResultLabel;

    /**
     * RegisterPanel 클래스의 객체 생성자.
     *
     */
    public RegisterPanel(MyFrame myFrame, NewLibMS lib)
    {
        this.myFrame = myFrame;
        this.lib = lib;
        
        Color panelColor = new Color(198, 198, 198);
        Color buttonColor = new Color(198, 209, 231);
        Color fieldColor = new Color(239, 242, 247);

        setLayout(null);
        setBackground(panelColor);
        
        //이용자 등록 화면
        userMenuButton = new JButton("이용자 등록");
        userMenuButton.setBounds(66, 165, 196, 99);
        userMenuButton.setBackground(buttonColor);
        add(userMenuButton);

        userPanel = new JPanel();
        userPanel.setLayout(null);
        userPanel.setBackground(panelColor);

        userBackButton = new JButton("뒤로");
        userBackButton.setBounds(18, 12, 60, 34); //tnwjd
        userBackButton.setBackground(buttonColor);
        userPanel.add(userBackButton);

        JLabel nameLabel = new JLabel("이름");
        nameLabel.setBounds(76, 93, 420, 25);
        userPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(76, 124, 420, 72);
        nameField.setBackground(fieldColor);
        userPanel.add(nameField);

        JLabel userIDLabel = new JLabel("학번");
        userIDLabel.setBounds(76, 235, 420, 25);
        userPanel.add(userIDLabel);

        userIDField = new JTextField();
        userIDField.setBounds(76, 266, 420, 72);
        userIDField.setBackground(fieldColor);
        userPanel.add(userIDField);

        userRegisterButton = new JButton("등록");
        userRegisterButton.setBounds(390, 371, 106, 60);
        userRegisterButton.setBackground(buttonColor);
        userPanel.add(userRegisterButton);

        userResultLabel = new JLabel("");
        userResultLabel.setBounds(76, 384, 304, 30);
        userPanel.add(userResultLabel);

        // 책 등록 화면
        bookMenuButton = new JButton("책 등록");
        bookMenuButton.setBounds(306, 165, 196, 99);
        bookMenuButton.setBackground(buttonColor);
        add(bookMenuButton);
        
        bookPanel = new JPanel();
        bookPanel.setLayout(null);
        bookPanel.setBackground(panelColor);

        bookBackButton = new JButton("뒤로");
        bookBackButton.setBounds(18, 12, 60, 34);
        bookBackButton.setBackground(buttonColor);
        bookPanel.add(bookBackButton);

        JLabel bookIDLabel = new JLabel("책 ID (ISBN)");
        bookIDLabel.setBounds(76, 57, 420, 24);
        bookPanel.add(bookIDLabel);

        bookIDField = new JTextField();
        bookIDField.setBounds(76, 83, 420, 58);
        bookIDField.setBackground(fieldColor);
        bookPanel.add(bookIDField);

        JLabel titleLabel = new JLabel("책 이름");
        titleLabel.setBounds(76, 158, 420, 24);
        bookPanel.add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(76, 184, 420, 58);
        titleField.setBackground(fieldColor);
        bookPanel.add(titleField);

        JLabel authorLabel = new JLabel("저자");
        authorLabel.setBounds(76, 259, 420, 24);
        bookPanel.add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(76, 285, 420, 58);
        authorField.setBackground(fieldColor);
        bookPanel.add(authorField);

        bookRegisterButton = new JButton("등록");
        bookRegisterButton.setBounds(233, 357, 106, 50);
        bookRegisterButton.setBackground(buttonColor);
        bookPanel.add(bookRegisterButton);

        bookResultLabel = new JLabel("");
        bookResultLabel.setBounds(76, 411, 420, 25);
        bookPanel.add(bookResultLabel);

        // 10장(2026-2학기)_Revision.pdf 31쪽: 버튼 이벤트 연결
        userMenuButton.addActionListener(this);
        bookMenuButton.addActionListener(this);
        userBackButton.addActionListener(this);
        bookBackButton.addActionListener(this);
        userRegisterButton.addActionListener(this);
        bookRegisterButton.addActionListener(this);
    }

    /**
     * 등록 화면의 입력란과 결과 문구를 초기화한다.
     */
    public void reset()
    {
        nameField.setText("");
        userIDField.setText("");
        bookIDField.setText("");
        titleField.setText("");
        authorField.setText("");
        userResultLabel.setText("");
        bookResultLabel.setText("");
    }

    /**
     * 선택한 등록 화면을 열거나 입력된 정보로 등록을 요청한다.
     *
     * @param  e  버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        // 10장(2026-2학기)_Revision.pdf 31쪽: getSource()로 버튼 구분
        Object src = e.getSource();

        if (src == userMenuButton) {
            reset();

            // 9장-Revision.pdf 23쪽·28쪽: 프레임의 내용 교체 후 다시 표시
            myFrame.setVisible(false);
            myFrame.setContentPane(userPanel);
            myFrame.setVisible(true);
        } else if (src == bookMenuButton) {
            reset();

            myFrame.setVisible(false);
            myFrame.setContentPane(bookPanel);
            myFrame.setVisible(true);
        } else if (src == userBackButton || src == bookBackButton) {
            myFrame.showRegisterPanel();
        } else if (src == userRegisterButton) {
            // PBL App/NewLibMS.java: 기존 이용자 등록 메소드 호출
            String userID = userIDField.getText();
            String name = nameField.getText();
            userResultLabel.setText(lib.registerNewBorrower(userID, name));
        } else if (src == bookRegisterButton) {
            // PBL App/NewLibMS.java: 기존 도서 등록 메소드 호출
            String bookID = bookIDField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            bookResultLabel.setText(lib.registerNewBook(bookID, title, author));
        }
    }
}