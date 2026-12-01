
public class TransactionController {

   private final TransactionDAO transaction = new TransactionDAO();
   private final AccountDAO accounts = new AccountDAO();
   private final String id;
   Customer customer;

   public TransactionController(String id) {
      this.id = id;
   }

   public String getId() {
      return id;
   }

   public void confirmDeposit(String accType, double amount) {

      Account acc = load(accType);

      acc.deposit(amount);

      double balance = acc.getBalance();

      transaction.updateBalance(id, balance, accType, "Deposit", amount, accounts.getAccountNo(id, accType));
   }

   public void confirmWithdrawal(String accType, double amount) {
      double balance;

      if (accType.equals("Cheque")) {

         ChequeAccount cheque = (ChequeAccount)load(accType);
         cheque.withdraw(amount);
         balance = cheque.getBalance();

      } else {
         InvestmentAccount investment = (InvestmentAccount) load(accType);
         investment.withdraw(amount);
         balance = investment.getBalance();

      }
      transaction.updateBalance(id, balance, accType, "Withdrawal", amount, accounts.getAccountNo(id, accType));

   }

   private Account load(String accType) {

      double balance = accounts.getBalance(id, accType);

      Customer customer = new Individual(id);

      switch (accType) {

         case "Cheque":
            return new ChequeAccount(customer, accounts.getAccountNo(id, accType), balance, "Gaborone");
         case "Investment":
            return new InvestmentAccount(customer, accounts.getAccountNo(id, accType), balance, "Gaborone", 500);
         case "Savings":
            return new SavingsAccount(customer, accounts.getAccountNo(id, accType), balance, "Gaborone");
         default:
            throw new IllegalArgumentException("Unknown account type: " + accType);
      }
   }

}
