public class SavingsAccount extends Account implements InterestPayable{

private static final double INTEREST_RATE=0.0005;

public SavingsAccount(Customer id, String accountNo, String branchName,  double balance){

super(id, accountNo, branchName, balance);
}

/*
public void calculateInterest(){
double interest=this.balance*INTEREST_RATE;
this.balance=this.balance+interest;
//return interest add to ArrayList or return

}

@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+accountNo+"\nBranch Name: "+branchName+ "Balance: "+balance;
return s; 
}
*/

}
