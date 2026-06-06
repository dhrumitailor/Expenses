// Transaction.java
public class Transaction {
    protected double amount;
    protected String date;

    public Transaction(double amount, String date) {
        this.amount = amount;
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }
}
