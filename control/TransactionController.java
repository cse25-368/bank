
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

      String accNo = accounts.getAccountNo(id, accType);
      Account acc = load(accType);

      acc.deposit(amount);

      double balance = acc.getBalance();

      transaction.newTransaction(id, balance, accType, "Deposit", amount, accNo);
   }

   public void confirmWithdrawal(String accType, double amount) {

      String accNo = accounts.getAccountNo(id, accType);
      double balance;

      if ("Cheque".equals(accType)) {
         ChequeAccount acc = (ChequeAccount) load(accType);

         acc.withdraw(amount);
         balance = acc.getBalance();

      } else {
         InvestmentAccount acc = (InvestmentAccount) load(accType);

         acc.withdraw(amount);
         balance = acc.getBalance();
      }
      transaction.newTransaction(id, balance, accType, "Withdrawal", amount, accNo);
   }

   private Account load(String accType) {

      String accNo = accounts.getAccountNo(id, accType);
      double balance = accounts.getBalance(accNo, accType);
      Customer customer = new Individual(id);

      switch (accType) {

         case "Cheque":
            return new ChequeAccount(customer, accNo, balance);
         case "Investment":
            return new InvestmentAccount(customer, accNo, balance);
         case "Savings":
            return new SavingsAccount(customer, accNo, balance);
         default:
            throw new IllegalArgumentException("Unknown account type: " + accType);
      }
   }

}
