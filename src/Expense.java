public class Expense extends Transaction {
    private String category;
    private String paymentMode;
    private String description;

    public Expense(double amount, String date, String category,
                   String paymentMode, String description) {
        super(amount, date);
        this.category = category;
        this.paymentMode = paymentMode;
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getDescription() {
        return description;
    }
}