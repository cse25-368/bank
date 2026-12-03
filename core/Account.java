
import java.util.ArrayList;

public abstract class Account {

    private Customer customer;
    private String accountNo;
    private double balance;
    private String branchName;
    private ArrayList<TransactionHistory> history = new ArrayList<>();

    public Account(Customer customer) {
        this.customer = customer;
    }

    public Account(Customer customer, String accountNo, double balance, String branchName) {
        this.customer = customer;
        this.accountNo = accountNo;
        this.balance = balance;
        this.branchName = branchName;
    }

    public Account(Customer customer, String accountNo, double balance) {
        this.customer = customer;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double deposit) {

        if (deposit > 0 && deposit != 0) {

            this.balance += deposit;
            setBalance(this.balance);
            addTransaction("Deposit", deposit);

        } else {
            System.out.println("ERROR: Invalid transaction amount!");
        }

    }

    public void addTransaction(String transaction, double amount) {

        TransactionHistory trans = new TransactionHistory(transaction, amount);
        history.add(trans);

    }

    public String printHistory() {
        
        String hist = "";
        for (int i = 0; i < history.size(); i++) {
            hist += (i + 1) + ". " + history.get(i) + "\n";
        }
        return hist;
    }

    public String toString() {

        String s = "Customer Information" +
                "\n\nBranch Name: " + branchName +
                "\nAccount Number: " + accountNo;
        return s;
    }

}