
import java.time.LocalDate;

public class InvestmentAccount extends Account implements InterestPayable {

    private Customer customer;
    private double INTEREST_RATE = 0.05;
    private static final double INITIAL_DEPOSIT = 500;
   
    public InvestmentAccount(Customer customer) {
        super(customer);
    }

    public InvestmentAccount(Customer customer, String accountNo, double balance, String branchName,
            double initialDeposit) {

        super(customer, accountNo, balance, branchName);

        if (initialDeposit == INITIAL_DEPOSIT) {
            this.setBalance(INITIAL_DEPOSIT);
        }
    }

    public void withdraw(double amount) {

        if (getBalance() >= amount) {

            setBalance(getBalance() - amount);
            customer.addTransaction("Withdraw", amount);
        } else {
            System.out.println("ERROR: Insufficient funds!");
        }
    }

    public void calculateInterest() {
        LocalDate today = LocalDate.now();

        if (today.getDayOfMonth() == 28) {
            double interest = getBalance() * INTEREST_RATE;
            setBalance(getBalance() + interest);
            customer.addTransaction("Interest", interest);
        }
    }

    @Override
    public String toString() {
        String s = "Customer Information" +
                "\n\nAccount Number: " + getAccountNo() +
                "\nCustomer ID: " + getCustomer().getId() +
                "\nBalance: " + getBalance() +
                "\nAccount Type: Investment" +
                "\nBranch Name: " + getBranchName();
        return s;
    }

}