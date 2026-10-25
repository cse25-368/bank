public class SavingsAccount extends Account implements InterestPayable{

private static final double INTEREST_RATE=0.0005;

public SavingsAccount(Customer id, String accountNo, String branchName,  double balance){

super(id, accountNo, branchName, balance);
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
