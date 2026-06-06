// Wallet.java
public class Wallet {
    private double totalMoneyAdded;
    private double currentBalance;

    public void addMoney(double amount) {
        totalMoneyAdded += amount;
        currentBalance += amount;
    }

    public void deductMoney(double amount) {
        currentBalance -= amount;
    }

    public void receiveMoney(double amount) {
        currentBalance += amount;
    }

    public double getTotalMoneyAdded() {
        return totalMoneyAdded;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }
}