public class ChequeAccount extends Account {

private Individual salary;
private Individual indId;
private Organisation orgId;

public ChequeAccount (Customer id, String accountNo, String branchName,  double balance, Individual indId, Individual salary){
super(id, accountNo, branchName, balance);
this.indId=indId;
this.salary=salary;
}

public ChequeAccount(Customer id, String accountNo, String branchName,  double balance, Organisation orgId){
super(id, accountNo, branchName, balance);
this.orgId=orgId;
}

public Individual getSalary(){
return salary;
}

/*public void withdraw(double amount){

if (this.balance >= amount){

this.balance = this.balance - amount;

}else{
System.out.println("ERROR: Insufficient funds!");
}
}

@Override
public String toString(){
String s="Customer Information" + "\n\nAccount Number: "+accountNo+"\nBranch Name: "+branchName+ "Balance: "+balance;
return s; 
}*/


}