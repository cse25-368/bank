public class InvestmentAccount extends Account implements InterestPayable{

private final double INTEREST_RATE=0.05;
private static final double INITIAL_DEPOSIT=500;
private double openingBalance;

public InvestmentAccount(Customer id, String accountNo, String branchName,  double balance, double INITIAL_DEPOSIT){

super(id, accountNo, branchName, balance);

this.setBalance(INITIAL_DEPOSIT);
}

@Override
public void deposit(double INITIAL_DEPOSIT){
super.deposit(INITIAL_DEPOSIT);
}

public void withdraw(double amount){

if (getBalance() >= amount){

setBalance(getBalance() - amount);

}else{
System.out.println("ERROR: Insufficient funds!");
}
}


public void calculateInterest(){
double interest=getBalance()*INTEREST_RATE;
setBalance(getBalance() + interest);
//return interest add to ArrayList or return

}


@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+getAccountNo()+"\nBranch Name: "+getBranchName()+ "Balance: "+getBalance();
return s; 
}




}