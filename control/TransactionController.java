
public class TransactionController {

   private final TransactionDAO transaction = new TransactionDAO();
   private final String id;
   HomeController use;
   Account account;
   ChequeAccount chequeAccount;

   public TransactionController(String id) {
      
      this.id = id;
      this.account.getCustomer().getId().equals(id);
   }

   public String getId() {
      return id;
   }

   public void confirmDeposit(double amount) {

      account.deposit(amount);
      double balance = account.getBalance();
      transaction.updateBalance(id, balance);
   }

   public void confirmWithdrawal(double amount) {

      chequeAccount.withdraw(amount);
   }

}
