package core;

public class ChequeAccount extends Account {

private Individual salary;
private Individual indId;
private Organisation orgId;

public ChequeAccount(String id){
    super(id);
}

public ChequeAccount (Individual salary, Customer id, String accountNo, double balance, String branchName){
super(id, accountNo, balance, branchName);
this.indId=id;
this.salary=salary;
}

public ChequeAccount (Customer id, String accountNo, double balance, String branchName){
super(id, accountNo, balance, branchName);
this.orgId=id;
}

public Individual getSalary(){

 if(today.getDayOfMonth() == 28){
setBalance(getBalance() + (double)getSalary());
indId.addTransaction("Salary", getSalary());    
    }
}

public boolean isIndividual() {
    return indId != null;
}

public boolean isOrganisation() {
    return orgId != null;
}

public String getHolderType() {
    if (isIndividual()) {
        return "Individual";
    } else {
        return "Organisation";
    }
}

public void withdraw(double amount){

if (getBalance() >= amount){

setBalance(getBalance() - amount);
if (getHolderType().equals("Individual")) {
    indId.addTransaction("Withdraw", amount);

} else {
    orgId.addTransaction("Withdraw", amount);
}

}else{
System.out.println("ERROR: Insufficient funds!");
}

}

@Override
public String toString(){
String s="Customer Information" + 
"\nCustomer ID: "+getId()+
"\n\nAccount Number: "+getAccountNo()+
 "\nBalance: "+getBalance()+
 "\nAccount Type: Cheque"+ 
 "\nBranch Name: "+getBranchName();
return s; 
}


}