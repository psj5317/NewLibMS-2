package DataBase;
import java.util.*;
import Info.*;
/**
 * 대출 데이터를 관리하는 LoanDB 클래스
 *
 * @author (2022320010 임연택, 2022320028 이지헌, 2023320012 강성하, 2023320010 박성준)
 * @version (2026.12.09)
 */
public class LoanDB
{
    private static ArrayList<Loan> loanDB;

    /**
     * LoanDB 클래스의 객체 생성자
     */
    public LoanDB()
    {
        loanDB = new ArrayList<Loan>();
    }

    /**
     * 대출 기록을 저장
     *
     * @param  loan  저장할 대출 기록
     */
    public void save(Loan loan)
    {
        loanDB.add(loan);
    }

    /**
     * 저장된 대출과 반납 기록을 터미널에 출력
     */
    public static void printRecords()
    {
        System.out.printf("=== 대출·반납 기록 ===%n");

        if (loanDB.isEmpty()) {
            System.out.printf("저장된 기록이 없습니다.%n");
            return;
        }

        for (Loan loan : loanDB) {
            String userID = loan.getBorrower().getUserID();
            String title = loan.getBook().getTitle();

            System.out.printf("[대출] 학번: %s / 도서: %s / 반납 예정일: %s%n",
                userID, title, loan.getDueDate());

            if (loan.getReturnDate() != null) {
                System.out.printf("[반납] 학번: %s / 도서: %s / 반납일: %s%n",
                    userID, title, loan.getReturnDate());
            }
        }
    }
}

