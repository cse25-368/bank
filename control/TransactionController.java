public class TransactionController{

HomeController log = new HomeController();
private String id;
Customer cus = new Customer(); 

public TransationController(){
this.id = log.getId();
cus=this.id;
}
public void confirmDeposit(double amount){
cus.deposit(amount);
}

public void confirmWithdrawal(double amount){
cus.withdraw(amount);
}

}
