
public class HomeController {

    AccountDAO dao = new AccountDAO();
    private final String id;
    private String accNo;

    public HomeController(String id) {
        this.id = id;
    }

    public String getAccNo(String accountType) {

        accNo = dao.getAccountNo(id, accountType);

        return accNo;
    }

    public String chequeBalance() {

        accNo = dao.getAccountNo(id, "Cheque");
        double balance = dao.getBalance(accNo, "Cheque");

        return String.format("P %.2f", balance);
    }

    public String investmentBalance() {

        accNo = dao.getAccountNo(id, "Investment");

        double balance = dao.getBalance(accNo, "Investment");

        return String.format("P %.2f", balance);
    }

    public String savingsBalance() {

        accNo = dao.getAccountNo(id, "Savings");

        double balance = dao.getBalance(accNo, "Savings");

        return String.format("P %.2f", balance);
    }

    public String name() {

        CustomerDAO dao = new CustomerDAO();
        String name = dao.getCustomerNames(id);
        return name;
    }

    public String displayHistory() {

        TransactionDAO transactionDAO = new TransactionDAO();
        String history = transactionDAO.getTransactionHistory(id);

        return history;
    }

}