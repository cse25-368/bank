import java.time.LocalDate;

public class SavingsAccount extends Account implements InterestPayable{

private static final double INTEREST_RATE=0.0005;
private Customer id;

public SavingsAccount(Customer id, String accountNo, String branchName,  double balance){

super(id, accountNo, branchName, balance);
}


public void calculateInterest(){
LocalDate today = LocalDate.now();

    if(today.getDayOfMonth() == 28){
    double interest=getBalance()*INTEREST_RATE;
setBalance(getBalance() + interest);
id.addTransaction("Interest", interest);    
    }

}

@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+getAccountNo()+"\nBranch Name: "+getBranchName()+ "Balance: "+getBalance();
return s; 
}


}
