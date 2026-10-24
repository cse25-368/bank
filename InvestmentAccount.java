public class InvestmentAccount extends Account implements InterestPayable{

private final double INTEREST_RATE=0.05;
private static final double INITIAL_DEPOSIT=500;
private double openingBalance;

public InvestmentAccount(Customer id, String accountNo, String branchName,  double balance, double INITIAL_DEPOSIT){

super(id, accountNo, branchName, balance);

openingBalance=INITIAL_DEPOSIT;
}

@Override
public void deposit(double INITIAL_DEPOSIT){
this.balance=this.balance+INITIAL_DEPOSIT;
}

/*public void withdraw(double amount){

if (this.balance >= amount){

this.balance = this.balance - amount;

}else{
System.out.println("ERROR: Insufficient funds!");
}
}

public void calculateInterest(){
double interest=this.balance*INTEREST_RATE;
this.balance=this.balance+interest;
//return interest add to ArrayList or return

}

@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+accountNo+"\nBranch Name: "+branchName+ "Balance: "+balance;
return s; 
}*/




}