package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import App.NewLibMS;
import Info.Book;
import Info.Loan;

/**
 * 학번으로 대출 목록을 확인하고 선택한 책을 연장하는 패널
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.10)
 */
public class ExtendPanel extends JPanel implements ActionListener
{
    private MyFrame myFrame;
    private NewLibMS lib;
    private JTextField userIDField;
    private JButton checkButton;
    private JButton backButton;
    private JLabel resultLabel;

    private String userID;
    private List<Loan> loans;
    private JButton[] extendButtons;
    private JTextArea[] bookAreas;

    /**
     * 학번을 입력하는 화면을 만든다.
     *
     * @param  myFrame  화면을 전환하는 프레임
     * @param  lib      대출 조회와 연장을 처리하는 시스템
     */
    public ExtendPanel(MyFrame myFrame, NewLibMS lib)
    {
        this.myFrame = myFrame;
        this.lib = lib;

        setLayout(null);
        setBackground(new Color(198, 198, 198)); // 11장 52쪽 예제 11-15

        JLabel userIDLabel = new JLabel("학번");
        userIDLabel.setLocation(76, 150);
        userIDLabel.setSize(420, 25);
        add(userIDLabel);

        userIDField = new JTextField();
        userIDField.setLocation(76, 185);
        userIDField.setSize(420, 72);
        add(userIDField);

        checkButton = new JButton("확인");
        checkButton.setLocation(235, 279);
        checkButton.setSize(106, 60);
        checkButton.setBackground(new Color(198, 209, 231));
        add(checkButton);
        checkButton.addActionListener(this); // 10장 31쪽: 버튼 이벤트 등록

        resultLabel = new JLabel("");
        resultLabel.setLocation(76, 350);
        resultLabel.setSize(420, 25);
        add(resultLabel);
    }

    /**
     * 학번을 확인하거나 선택한 책을 연장한다.
     *
     * @param  e  버튼을 눌렀을 때 발생하는 이벤트 객체
     */
    public void actionPerformed(ActionEvent e)
    {
        Object src = e.getSource(); // 10장 31쪽: 누른 버튼 확인

        if (src == checkButton) {
            userID = userIDField.getText(); // 11장 37쪽: 입력값 읽기

            // 7장_Revision.pdf 26쪽·58쪽: ArrayList 생성과 List 선언
            loans = new ArrayList<Loan>();
            String result = lib.extendLoan(userID, null, loans);
            resultLabel.setText(result);

            if (result.equals("")) { // 6장.pdf 28쪽: 문자열 내용 비교
                showLoanList();
            }
        } else if (src == backButton) {
            myFrame.showExtendPanel();
        } else {
            for (int i = 0; i < extendButtons.length; i++) {
                if (src == extendButtons[i]) {
                    Loan loan = loans.get(i); // 7장_Revision.pdf 27쪽: get()
                    lib.extendLoan(userID, loan.getBook().getBookID(), null);
                    bookAreas[i].setText(bookText(i)); // 연장된 날짜 다시 표시
                    return;
                }
            }
        }
    }

    /**
     * 조회한 책과 책별 연장 버튼을 별도 화면에 표시한다.
     */
    private void showLoanList()
    {
        // 9장-Revision.pdf 44~46쪽: 목록과 버튼 위치 지정
        JPanel listPanel = new JPanel();
        listPanel.setLayout(null);
        listPanel.setBackground(new Color(198, 198, 198));

        backButton = new JButton("뒤로");
        backButton.setLocation(28, 20); 
        backButton.setSize(80,40);
        backButton.setBackground(new Color(198, 209, 231));
        backButton.addActionListener(this);
        listPanel.add(backButton);

        // 9장-Revision.pdf 47쪽 예제 9-7
        bookAreas = new JTextArea[loans.size()];
        extendButtons = new JButton[loans.size()];

        for (int i = 0; i < loans.size(); i++) {
            int y = 95 + i * 103;

            // 11장(2026-2학기).pdf 34~37쪽
            bookAreas[i] = new JTextArea(bookText(i));
            bookAreas[i].setEditable(false);
            bookAreas[i].setBackground(new Color(198, 198, 198));
            bookAreas[i].setBounds(52, y, 350, 78);
            listPanel.add(bookAreas[i]);

            extendButtons[i] = new JButton("연장");
            extendButtons[i].setBounds(416, y + 9, 106, 60);
            extendButtons[i].setBackground(new Color(198, 209, 231));
            extendButtons[i].addActionListener(this);
            listPanel.add(extendButtons[i]);
        }
        myFrame.setVisible(false);
        myFrame.setContentPane(listPanel);
        myFrame.setVisible(true);
    }

    /**
     * 해당 줄에 표시할 책 정보를 만든다.
     *
     * @param  index  대출 목록의 위치
     * @return 책 번호, 제목, 저자, 반납 예정일
     */
    private String bookText(int index)
    {
        Loan loan = loans.get(index);
        Book book = loan.getBook();

        return (index + 1) + ". 책 번호: " + book.getBookID()
               + "\n도서: " + book.getTitle() + " / 저자: " + book.getAuthor()
               + "\n반납 예정일: " + loan.getDueDate();
    }
}