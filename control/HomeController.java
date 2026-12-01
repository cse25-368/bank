
public class HomeController {

    AccountDAO dao = new AccountDAO();
    private final String id;
    private String accNo;

    public HomeController(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public double cheqBalance() {

        accNo = dao.getAccountNo(id, "Cheque");

        double balance = dao.getBalance(accNo, "Cheque");
        return balance;
    }

    public double invBalance() {

        accNo = dao.getAccountNo(id, "Investment");

        double balance = dao.getBalance(accNo, "Investment");
        return balance;
    }

    public double savBalance() {

        accNo = dao.getAccountNo(id, "Savings");

        double balance = dao.getBalance(accNo, "Savings");
        return balance;
    }

    public String history() {

        TransactionDAO transactionDAO = new TransactionDAO();
        String history = transactionDAO.getTransactionHistory(id);

        return history;
    }

}