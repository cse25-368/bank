package core;

abstract class Account{

private Customer id;
private String accountNo;
private double balance;
private String branchName;

public Account(String id){
    this.id =id;
}

public Account(Customer id, String accountNo, double balance, String branchName){
 this.id=id;
this.accountNo=accountNo;
this.balance=balance;
this.branchName=branchName;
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

if (deposit > 0 && deposit!=0){
this.balance+= deposit;
}
else{
System.out.println("ERROR: Invalid transaction amount!");
}
id.addTransaction("Deposit", deposit);
}

public String toString(){

String s="Customer Information" +
"\n\nBranch Name: "+branchName+ 
"\nAccount Number: "+accountNo;
return s; 
}


}