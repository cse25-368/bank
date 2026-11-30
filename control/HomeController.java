
public class HomeController {

    AccountDAO dao = new AccountDAO();
    Customer cus;
    LoginBoundary lo = new LoginBoundary();
    Account account;
    private String id;
//private String userID;

    public HomeController() {
        this.id = lo.getUser();
        this.account.getCustomer().getId().equals(id);
    }/*
   public HomeController() {
        this.id = this.userID;
        this.account.getCustomer().getId().equals(id);
    }

    // retrieves customer ID belonging to logged in user
    public String getUser(String name) {
        userID = name;
        return userID;
    }*/

    public String getId() {
        return id;
    }

    public double cheqBalance() {

        double balance = dao.getBalance(cus.getId(), "cheque");
        return balance;
    }

    public String history() {
        return cus.printHistory();
    }

    public double invBalance() {
        double balance = dao.getBalance(cus.getId(), "investment");
        return balance;
    }

    public double savBalance() {
        double balance = dao.getBalance(cus.getId(), "savings");
        return balance;
    }
}