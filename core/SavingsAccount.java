
import java.time.LocalDate;

public class SavingsAccount extends Account implements InterestPayable {

    private static final double INTEREST_RATE = 0.0005;

    public SavingsAccount(Customer customer) {
        super(customer);
    }

    public SavingsAccount(Customer customer, String accountNo, double balance) {

        super(customer, accountNo, balance);
    }

    public SavingsAccount(Customer customer, String accountNo, double balance, String branchName) {

        super(customer, accountNo, balance, branchName);
    }

    public void calculateInterest() {

        LocalDate today = LocalDate.now();

        if (today.getDayOfMonth() == 28) {

            double interest = getBalance() * INTEREST_RATE;

            setBalance(getBalance() + interest);
            addTransaction("Interest", interest);
        }

    }

    @Override
    public String toString() {
        String s = "Customer Information" +
                "\n\nAccount Number: " + getAccountNo() +
                "\nCustomer ID: " + getCustomer().getId() +
                "\nBalance: " + getBalance() +
                "\nAccount Type: Savings" +
                "\nBranch Name: " + getBranchName();
        return s;
    }

}
