package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 도서관 관리 시스템의 첫 화면을 구성하는 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class MenuPanel extends JPanel implements ActionListener
{
    private MyFrame myFrame;

    private JButton borrowButton;
    private JButton returnButton;
    private JButton registerButton;
    private JButton extendButton;
    private JButton loanViewButton;
    private JButton recordButton;

    /**
     * MenuPanel 클래스의 객체 생성자.
     *
     * @param  myFrame  화면 전환을 관리하는 프레임
     */
    public MenuPanel(MyFrame myFrame)
    {
        this.myFrame = myFrame;

        setLayout(null);

        setBackground(new Color(198, 198, 198));

        borrowButton = new JButton("대출");
        returnButton = new JButton("반납");
        registerButton = new JButton("등록");
        extendButton = new JButton("대출 연장");
        loanViewButton = new JButton("대출현황조회");
        recordButton = new JButton("기록");

        borrowButton.setLocation(66, 33);
        borrowButton.setSize(196, 99);
        returnButton.setLocation(306, 33);
        returnButton.setSize(196, 99);

        registerButton.setLocation(66, 171);
        registerButton.setSize(196, 99);
        extendButton.setLocation(306, 171);
        extendButton.setSize(196, 99);

        loanViewButton.setLocation(66, 309);
        loanViewButton.setSize(196, 99);
        recordButton.setLocation(306, 309);
        recordButton.setSize(196, 99);

        JButton[] buttons = {
            borrowButton, returnButton,
            registerButton, extendButton,
            loanViewButton, recordButton};

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBackground(new Color(200, 200, 230));
            buttons[i].setForeground(Color.BLACK);

            buttons[i].setBorderPainted(false); 
            add(buttons[i]);
        }

        borrowButton.addActionListener(this);
        returnButton.addActionListener(this);
        registerButton.addActionListener(this);
        loanViewButton.addActionListener(this);
        recordButton.addActionListener(this);
        extendButton.addActionListener(this);
    }

    /**
     * 누른 메뉴 버튼에 해당하는 화면을 보여준다.
     *
     * @param  e  메뉴 버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        Object src = e.getSource();

        if (src == borrowButton) {
            myFrame.showLoanPanel();
        } else if (src == returnButton) {
            myFrame.showReturnPanel();
        } else if (src == registerButton) {
            myFrame.showRegisterPanel();
        } else if (src == loanViewButton) {
            myFrame.showLoanViewPanel();
        } else if (src == recordButton) {
            myFrame.showRecordPanel();
        } else if (src == extendButton) {
            myFrame.showExtendPanel();
        }
    }
}