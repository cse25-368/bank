import core.ChequeAccount;
import core.InvestmentAccount;
import core.SavingsAccount;

public class CreateAccountController{

private String userType;
private String accType;
private String accNo;
private String name;
private String surname;
private String id;
private CustomerDAO reg = new CustomerDAO();
private AccountDAO acc = new AccountDAO();

public void register(String id, String name, String surname, String number, String address, String password, String other){
this.name=name;
this.surname=surname;
this.id=id;

Customer cus = new Customer(id, name, surname, number, address, password);
reg.registerCustomer(id, userType, password, name, surname, number, address, other);

acc.createAccount(id, accType, "Gaborone", 0);

if (accType.equals("Cheque")){
new ChequeAccount(id,accNo,0,"Gaborone"); 
}else if(accType.equals("Investment")){
    new InvestmentAccount(id,accNo,0,"Gaborone");
}else{
    new SavingsAccount(id,accNo,0,"Gaborone");
}

}
//Customer id, String accountNo, double balance, String branchName

public void forIndividual(){
this.userType="Individual";
}

public void forOrganisation(){
this.userType="Organisation";
}

public void forCheque(){
this.accType="Cheque";
}

public void forInvestment(){
this.accType="Investment";
}

public void forSavings(){
this.accType="Savings";
}

public String makeAccNo(String name, String surname, String id){
 String accNo = "" + name.charAt(0) + surname.charAt(0) + number.substring(number.length() - 4);
 return accNo;
}

}
