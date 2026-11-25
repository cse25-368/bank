
public class HomeController{

    AccountDAO acc = new AccountDAO();
   Customer cus; //= new Individual(); 
LoginBoundary lo = new LoginBoundary();
Account account;
private String id;

public HomeController(){
this.id = lo.getUser();
this.account.getCustomer().getId().equals(id); 
}

public String getId(){return id;}

public double cheqBalance() {
    
    double balance = acc.getBalance(cus.getId(), "cheque");
    return balance;
}

public String history(){
    //ChequeAccount cheq = cus;
 //   
 return cus.printHistory();
     }

public double invBalance(){
 double balance = acc.getBalance(cus.getId(), "investment");
    return balance;
}


public double savBalance(){
  double balance = acc.getBalance(cus.getId(), "savings");
    return balance;
}
}