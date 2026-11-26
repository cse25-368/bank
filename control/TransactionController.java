
public class TransactionController {

   TransactionDAO trans = new TransactionDAO();
   String id;
   Customer cus;
   LoginBoundary lo = new LoginBoundary();
   Account account;
   ChequeAccount chequeAccount;

   public TransactionController() {
      this.id = lo.getUser();
      this.account.getCustomer().getId().equals(id);
   }

   public void confirmDeposit(double amount) {
      account.deposit(amount);
      double balance = account.getBalance();
      trans.updateBalance(id, balance);
   }

   public void confirmWithdrawal(double amount) {

      chequeAccount.withdraw(amount);
   }

}
