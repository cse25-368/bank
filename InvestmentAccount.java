public class InvestmentAccount extends Account implements InterestPayable{

private final double INTEREST_RATE=0.05;
private static final double INITIAL_DEPOSIT=500;
private Customer id;
private double openingBalance;

public InvestmentAccount(Customer id, String accountNo, String branchName,  double balance, double initialDeposit){

super(id, accountNo, branchName, balance);

if(initialDeposit==INITIAL_DEPOSIT){
this.openingBalance = INITIAL_DEPOSIT;
}
this.setBalance(openingBalance);

}

public void withdraw(double amount){

if (getBalance() >= amount){

setBalance(getBalance() - amount);
id.addTransaction("Withdraw", amount);
}else{
System.out.println("ERROR: Insufficient funds!");
}
}


public void calculateInterest(){
double interest=getBalance()*INTEREST_RATE;
setBalance(getBalance() + interest);
id.addTransaction("Interest", interest);

}


@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+getAccountNo()+"\nBranch Name: "+getBranchName()+ "Balance: "+getBalance();
return s; 
}




}