package control;

/*import gui.LoginBoundary;
import core.*;*/

public class HomeController{

    Customer cus = new Customer(); 
LoginBoundary lo = new LoginBoundary();
private String id;

public HomeController(){
this.id = lo.getUser();
cus=this.id;
}

public String getId(){return id;}

public double cheqBalance(){
    ChequeAccount cheq = cus;
    cheq.getBalance();
return cheq;
}

public String cheqHistory(){
    ChequeAccount cheq = cus;
    cheq.printHistory();
    return cheq;
}

public double invBalance(){
    InvestmentAccount inv = cus;
    inv.getBalance();
return inv;
}

public String invHistory(){
    InvestmentAccount inv = cus;
    inv.printHistory();
    return inv;
}

public double savBalance(){
    SavingsAccount sav = cus;
    sav.getBalance();
return sav;
}

public String savHistory(){
    SavingsAccount sav = cus;
    sav.printHistory();
    return sav;
}

}