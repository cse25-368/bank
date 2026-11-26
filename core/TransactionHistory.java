
import java.time.LocalTime;
import java.time.LocalDate;

public class TransactionHistory {

    private String transaction;
    private double amount;
    private LocalDate date;
    private LocalTime time;
    private Individual ind;

    public TransactionHistory(String transaction, double amount) {

        this.transaction = transaction;
        this.amount = amount;
        this.date = LocalDate.now();
        this.time = LocalTime.now();

    }

    public TransactionHistory(String transaction, Individual amount) {

        this.transaction = transaction;
        this.amount = ind.getSalary();
        this.date = LocalDate.now();
        this.time = LocalTime.now();
    }

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate() {
        LocalDate date = LocalDate.now();
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime() {
        LocalTime time = LocalTime.now();
        this.time = time;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        String s = "\nTransaction: " + transaction +
                "\nAmount: " + amount +
                "\nDate: " + date +
                "\nTime: " + time;
        return s;
    }

}