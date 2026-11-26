
import java.time.LocalDate;

public class SavingsAccount extends Account implements InterestPayable {

    private static final double INTEREST_RATE = 0.0005;
    private Customer id;

    public SavingsAccount(Customer id) {
        super(id);
    }

    public SavingsAccount(Customer id, String accountNo, double balance, String branchName) {

        super(id, accountNo, balance, branchName);
    }

    public void calculateInterest() {
        LocalDate today = LocalDate.now();

        if (today.getDayOfMonth() == 28) {
            double interest = getBalance() * INTEREST_RATE;
            setBalance(getBalance() + interest);
            id.addTransaction("Interest", interest);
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
