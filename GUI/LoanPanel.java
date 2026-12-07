package GUI;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.*;

/**
 * LoanPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class LoanPanel extends JPanel implements ActionListener
{
    private JTextField userIDField; 
    private JTextField bookIDField;  
    
    private JButton backButton;  
    private JButton checkButton; 
    private JButton loanButton; 
    
    private JLabel loanCountLabel; 
    private JTextArea bookInfoArea;
    

    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(MyFrame frame,NewLibMS libMS){ 
        this.frame = frame; 
        this.libMS = libMS; 
        setLayout(new BorderLayout(10,10)); 
        
        // 1. 상단: [뒤로] 버튼
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backButton = new JButton("뒤로");
        backButton.addActionListener(this);
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        // 2. 중앙: 3행 구조 (1행: 학번 + 현재대출권수 / 2행: 책번호 / 3행: 입력 + 대출 버튼)
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 12));

        // [1행] 왼쪽: 학번 입력칸 + "학번" 라벨 / 오른쪽: "현재 대출권수:" + "0 / 3"
        JPanel row1 = new JPanel(new GridLayout(1, 2, 10, 0));
        
        JPanel userIdPanel = new JPanel(new BorderLayout(5, 0));
        userIDField = new JTextField(); 
        JPanel userIdPanel = new JPanel(new BorderLayout(5, 0));
        userIDPanel.add(userIDField, BorderLayout.CENTER);
        userIDPanel.add(new JLabel("학번"), BorderLayout.EAST);

        JPanel countPanel = new JPanel(new GridLayout(2, 1));
        countPanel.add(new JLabel("현재 대출권수:", SwingConstants.CENTER));
        loanCountLabel = new JLabel("0 / 3", SwingConstants.CENTER);
        countPanel.add(loanCountLabel);

        row1.add(userIdPanel);
        row1.add(countPanel);

        // [2행] 왼쪽: 책번호 입력칸 + "책번호" 라벨 / 오른쪽: 빈 공간
        JPanel row2 = new JPanel(new GridLayout(1, 2, 10, 0));
        
        JPanel bookIdPanel = new JPanel(new BorderLayout(5, 0));
        bookIDField = new JTextField(); 
        JPanel bookIdPanel = new JPanel(new BorderLayout(5, 0));
        bookIDPanel.add(bookIDField, BorderLayout.CENTER);
        bookIDPanel.add(new JLabel("책번호"), BorderLayout.EAST);

        row2.add(bookIdPanel);
        row2.add(new JLabel("")); // 오른쪽 여백 맞춤

        // [3행] [입력] 버튼 + [대출] 버튼
        JPanel row3 = new JPanel(new GridLayout(1, 2, 10, 0));
        checkButton = new JButton("입력");
        loanButton = new JButton("대출");
        checkButton.addActionListener(this);
        loanButton.addActionListener(this);

        row3.add(checkButton);
        row3.add(loanButton);

        centerPanel.add(row1);
        centerPanel.add(row2);
        centerPanel.add(row3);
        add(centerPanel, BorderLayout.CENTER);

        // 3. 하단: 책 정보 표시 영역
        bookInfoArea = new JTextArea(3, 20);
        bookInfoArea.setText("입력 클릭 시 책정보 표시");
        bookInfoArea.setEditable(false);
        add(bookInfoArea, BorderLayout.SOUTH);
        
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
        
    }
}