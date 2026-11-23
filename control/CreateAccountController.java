public class CreateAccountController{

private String userType;
private String accType;

public void register(String id, String name, String surname, String number, String address, String password){

Customer cus = new Customer(id, name, surname, number, address, password)
}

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

}
