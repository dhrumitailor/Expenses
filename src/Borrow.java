// Borrow.java
public class Borrow extends Transaction {
    private String personName;
    private String reason;
    private boolean paid;

    public Borrow(double amount, String date, String personName, String reason) {
        super(amount, date);
        this.personName = personName;
        this.reason = reason;
        this.paid = false;
    }

    public String getPersonName() {
        return personName;
    }

    public String getReason() {
        return reason;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        paid = true;
    }
}
