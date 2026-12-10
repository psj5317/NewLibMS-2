package GUI;

import javax.swing.*;
import java.awt.*;
import App.NewLibMS;

/**
 * 대출과 반납 기록을 표시하는 패널
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class RecordPanel extends JPanel
{
    private NewLibMS lib;
    private JTextArea recordArea;

    /**
     * RecordPanel 클래스의 객체 생성자.
     *
     * @param  lib  대출과 반납 기록을 조회하는 도서관 관리 시스템
     */
    public RecordPanel(NewLibMS lib)
    {
        this.lib = lib;
        setLayout(null);
        Color panelColor = new Color(198, 198, 198);
        setBackground(panelColor);

        recordArea = new JTextArea();
        recordArea.setBackground(panelColor);
        recordArea.setEditable(false);

        //여러 줄의 글을 스크롤
        recordArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(recordArea);
        scrollPane.setBounds(16, 40, 540, 380);
        add(scrollPane);
    }

    // /**
    // * 현재 대출과 반납 기록을 화면에 표시한다.
    // */
    // public void refresh()
    // {
    // recordArea.setText(lib.getRecords());
    // }
}