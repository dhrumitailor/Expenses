// AlertManager.java
import java.util.ArrayList;

public class AlertManager {

    public static boolean checkSmallTransactionAlert(ArrayList<Expense> expenses) {
        double smallExpenseTotal = 0;

        for (Expense e : expenses) {
            if (e.getAmount() >= 0 && e.getAmount() <= 20) {
                smallExpenseTotal += e.getAmount();
            }
        }

        return smallExpenseTotal >= 50;
    }
}