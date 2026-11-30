
public class HomeController {

    AccountDAO dao = new AccountDAO();
    private final String id;

    public HomeController(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public double cheqBalance() {

        double balance = dao.getBalance(id, "cheque");
        return balance;
    }

    public String history() {

        TransactionDAO transactionDAO = new TransactionDAO();
        String history = transactionDAO.getTransactionHistory(id);

        return history;
    }

    public double invBalance() {
        double balance = dao.getBalance(id, "investment");
        return balance;
    }

    public double savBalance() {
        double balance = dao.getBalance(id, "savings");
        return balance;
    }
}