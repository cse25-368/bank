
public class TransactionController {

   TransactionDAO trans = new TransactionDAO();
   String id;
   Customer cus;
   LoginBoundary lo = new LoginBoundary();
   Account account;
   ChequeAccount chequeAccount;
   //private String userID;

  public TransactionController() {
      this.id = lo.getUser();
      this.account.getCustomer().getId().equals(id);
   }
 /*
    public TransactionController() {
        this.id = this.userID;
        this.account.getCustomer().getId().equals(id);
    }

    // retrieves customer ID belonging to logged in user
    public String getUser(String name) {
        userID = name;
        return userID;
    }*/

   public void confirmDeposit(double amount) {
      account.deposit(amount);
      double balance = account.getBalance();
      trans.updateBalance(id, balance);
   }

   public void confirmWithdrawal(double amount) {

      chequeAccount.withdraw(amount);
   }

}
