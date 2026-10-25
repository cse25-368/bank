abstract class Account{

private String branchName;
private String accountNo;
private double balance;
private Customer id;

public Account(Customer id, String accountNo, String branchName,  double balance){
 this.id=id;
this.accountNo=accountNo;
this.branchName=branchName;
this.balance=balance;
}

public Customer getId(){
return id;
}

public void setId(Customer id){
this.id=id;
}

public String getAccountNo(){
return accountNo;
}

public void setAccountNo(String accountNo){
this.accountNo=accountNo;
}

public String getBranchName(){
return branchName;
}

public void setBranchName(String branchName){
this.branchName=branchName;
}

public double getBalance(){
return balance;
}

public void setBalance(double deposit){

this.balance+= deposit;

id.addTransaction("Deposit", deposit);
}


public void deposit(double deposit){

if (deposit > 0){
this.balance+= deposit;
}
else{
System.out.println("ERROR: Invalid transaction amount!");
}
id.addTransaction("Deposit", deposit);
}


/*public String determineAccountType(){

if((this.investmentId==null && this.savingsId==null) && this.chequeId != null){
type="Cheque Account";}
else if(((this.chequeId==null && this.savingsId==null) && this.investmentId!= null)){
type="Investment Account";}
else {type="Savings Account";}
return type;

}*/

public String toString(){

String s="Customer Information" +"\n\nBranch Name: "+branchName+ "\nAccount Number: "+accountNo;
return s; 
}


}