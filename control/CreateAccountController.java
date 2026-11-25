

public class CreateAccountController{

    private String userType;
    private String accType;
    private String accNo;
    private CustomerDAO reg = new CustomerDAO();
    private AccountDAO acc = new AccountDAO();


    public void register(String id, String name, String surname, String number, String address, String password, String other){
    
       accNo= makeAccNo(name, surname, id);

             
        reg.registerCustomer(id, userType, password, name, surname, number, address, other);

        acc.createAccount(accNo, id, accType, "Gaborone", 0);

        
if(userType.equals("Individual")){
    Employer emp = new Employer(other, "08712345");
  Individual in=new Individual(surname, name, id, number, address, password,emp);
  if ("Cheque".equals(accType)){
        new ChequeAccount(in, in, accNo,0,"Gaborone"); 
        }//Individual employer, Customer id, String accountNo, double balance, String branchName
        else if("Investment".equals(accType)){
            new InvestmentAccount(in, accNo, 0, "Gaborone", 500);
        }//Customer id, String accountNo, double balance, String branchName, double initialDeposit
        else{
            new SavingsAccount(in, accNo, 0, "Gaborone");
        }//Customer id, String accountNo, double balance, String branchName
    }
else{
    Organisation org =new Organisation(other, name, id, number, address, password);
  if ("Cheque".equals(accType)){
        new ChequeAccount(org, accNo,0,"Gaborone"); 
        }//Individual employer, Customer id, String accountNo, double balance, String branchName
        else if("Investment".equals(accType)){
            new InvestmentAccount(org, accNo, 0, "Gaborone", 500);
        }//Customer id, String accountNo, double balance, String branchName, double initialDeposit
        else{
            new SavingsAccount(org, accNo, 0, "Gaborone");
        }
    }


    //Customer id, String accountNo, double balance, String branchName  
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

public String makeAccNo(String name, String surname, String id){
 String accNo = "" + name.charAt(0) + surname.charAt(0) + id.substring(id.length() - 4);
 return accNo;
}

}
