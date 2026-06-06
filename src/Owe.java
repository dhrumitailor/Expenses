// Owe.java
public class Owe extends Transaction {
    private String personName;
    private String reason;
    private boolean received;

    public Owe(double amount, String date, String personName, String reason) {
        super(amount, date);
        this.personName = personName;
        this.reason = reason;
        this.received = false;
    }

    public String getPersonName() {
        return personName;
    }

    public String getReason() {
        return reason;
    }

    public boolean isReceived() {
        return received;
    }

    public void markAsReceived() {
        received = true;
    }
}