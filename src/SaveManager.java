import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class SaveManager {

    private static final String FILE_NAME = "expenses.txt";

    public static void saveExpenses(ArrayList<Expense> expenses) {

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Expense e : expenses) {

                String line =
                        e.getAmount() + "," +
                        e.getDate() + "," +
                        e.getCategory() + "," +
                        e.getPaymentMode() + "," +
                        e.getDescription();

                writer.write(line);
                writer.newLine();
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}