package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 도서관 관리 시스템의 창과 화면 전환을 관리하는 클래스
 *
 * @author (202230228 이지헌)
 * @version (2026.12.09)
 */
public class MyFrame extends JFrame implements ActionListener
{
    private MenuPanel menuPanel;
    private LoanPanel loanPanel;
    private ReturnPanel returnPanel;
    private RegisterPanel registerPanel;
    private LoanViewPanel loanViewPanel;
    private RecordPanel recordPanel;
    private JButton homeButton;

    /**
     * MyFrame 클래스의 객체 생성자.
     *
     * @param  lib  각 패널에서 사용하는 도서관 관리 시스템
     */
    public MyFrame()
    {
        NewLibMS lib = new NewLibMS();
        setTitle("NewLibMS");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menuPanel = new MenuPanel(this);
        loanPanel = new LoanPanel(lib);
        returnPanel = new ReturnPanel(lib);
        registerPanel = new RegisterPanel(this,lib);
        loanViewPanel = new LoanViewPanel(this,lib);
        recordPanel = new RecordPanel(lib);

        homeButton = new JButton("뒤로");
        homeButton.setBackground(new Color(198, 209, 231));
        homeButton.addActionListener(this);

        showMenuPanel();
    }

    /**
     * 뒤로 버튼을 누르면 메인 메뉴를 보여준다.
     *
     * @param  e  버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        // 10장(2026-2학기)_Revision.pdf 31쪽: getSource()로 버튼 확인
        if (e.getSource() == homeButton) {
            showMenuPanel();
        }
    }

    /**
     * 프로그램 초기 메뉴 화면
     */
    public void showMenuPanel()
    {
        setVisible(false);
        setContentPane(menuPanel);
        setVisible(true);
    }

    /**
     * 대출 화면
     */
    public void showLoanPanel()
    {
        loanPanel.reset();
        showPanel(loanPanel);
    }

    /**
     * 반납 화면
     */
    public void showReturnPanel()
    {
        returnPanel.reset();
        showPanel(returnPanel);
    }

    /**
     * 등록 화면
     */
    public void showRegisterPanel()
    {
        showPanel(registerPanel);
    }

    /**
     * 대출현황조회 화면
     */
    public void showLoanViewPanel()
    {
        showPanel(loanViewPanel);
    }

    /**
     * 기록 화면
     */
    public void showRecordPanel()
    {
        showPanel(recordPanel);
    }

    /**
     * 뒤로 버튼과 선택한 패널을 한 화면에 배치
     *
     * @param  panel  창에 표시할 패널
     */
    private void showPanel(JPanel panel)
    {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(homeButton);

        JPanel screen = new JPanel(new BorderLayout());
        screen.add(topPanel, BorderLayout.NORTH);
        screen.add(panel, BorderLayout.CENTER);
        setVisible(false);
        setContentPane(screen);
        setVisible(true);
    }
}