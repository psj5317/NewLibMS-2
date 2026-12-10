package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import App.NewLibMS;

/**
 * 대출 가능한 도서와 대출 중인 도서 목록을 보여주는 패널
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class LoanViewPanel extends JPanel implements ActionListener
{
    private MyFrame myFrame;
    private NewLibMS lib;
    private JButton forLoanButton;
    private JButton onLoanButton;
    private JButton backButton;
    private JPanel listPanel;
    private JLabel titleLabel;
    private JTextArea listArea;

    /**
     * LoanViewPanel 클래스의 객체 생성자.
     *
     * @param  myFrame  화면을 전환하는 프레임
     * @param  lib      도서 목록을 조회하는 도서관 관리 시스템
     */
    public LoanViewPanel(MyFrame myFrame, NewLibMS lib)
    {
        this.myFrame = myFrame;
        this.lib = lib;

        Color panelColor = new Color(198, 198, 198);
        Color buttonColor = new Color(198, 209, 231);
        setLayout(null);
        setBackground(panelColor);

        forLoanButton = new JButton("대출 가능 도서 목록");
        forLoanButton.setBounds(66, 165, 196, 99);
        forLoanButton.setBackground(buttonColor);
        add(forLoanButton);

        onLoanButton = new JButton("대출 중인 도서 목록");
        onLoanButton.setLocation(306, 165); 
        onLoanButton.setSize(196,99);
        onLoanButton.setBackground(buttonColor);
        add(onLoanButton);

        listPanel = new JPanel();
        listPanel.setLayout(null);
        listPanel.setBackground(panelColor);

        backButton = new JButton("뒤로");
        backButton.setLocation(18, 12); 
        backButton.setSize(60,34);
        backButton.setBackground(Color.LIGHT_GRAY);
        listPanel.add(backButton);

        titleLabel = new JLabel("");
        add(titleLabel, BorderLayout.CENTER);
        titleLabel.setLocation(16, 60); 
        titleLabel.setSize(540,27);
        listPanel.add(titleLabel);

        listArea = new JTextArea();
        listArea.setBackground(panelColor);
        listArea.setEditable(false);

        listArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(listArea);
        scrollPane.setLocation(16, 94); 
        scrollPane.setSize(540,337);
        listPanel.add(scrollPane);

        forLoanButton.addActionListener(this);
        onLoanButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    /**
     * 선택한 도서 목록을 표시하거나 목록 선택 화면으로 돌아간다.
     *
     * @param  e  버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        Object src = e.getSource();

        if (src == backButton) {
            // PBL GUI/MyFrame.java: 대출현황조회 화면을 여는 기존 메소드
            myFrame.showLoanViewPanel();
            return;
        }

        if (src == forLoanButton) {
            titleLabel.setText("=== 대출 가능한 도서 목록 ===");
            listArea.setText(lib.displayBooksForLoan());
        } else if (src == onLoanButton) {
            titleLabel.setText("=== 대출 중인 도서 목록 ===");
            listArea.setText(lib.displayBooksOnLoan());
        }

        myFrame.setVisible(false);
        myFrame.setContentPane(listPanel);
        myFrame.setVisible(true);
    }
}