
public class CreateAccountController {

    private String userType;
    private String accType;
    private String accNo;
    private CustomerDAO reg = new CustomerDAO();
    private AccountDAO acc = new AccountDAO();

    public void register(String id, String name, String surname, String number, String address, String password,
            String other) {

        // create an account number for customer from makeAccNo()
        accNo = makeAccNo(name, surname, id);

        // insert new customer record
        reg.registerCustomer(id, userType, password, name, surname, number, address, other);

        // insert new account record
        acc.createAccount(accNo, id, accType, "Gaborone", 0);

        // instantiation of customer type
        if (userType.equals("Individual")) {
            Employer emp = new Employer(other, "01234567");
            Individual in = new Individual(surname, name, id, number, address, password, emp);
            if ("Cheque".equals(accType)) {
                new ChequeAccount(in, in, accNo, 0, "Gaborone");
            } else if ("Investment".equals(accType)) {
                new InvestmentAccount(in, accNo, 0, "Gaborone", 500);
            } else {
                new SavingsAccount(in, accNo, 0, "Gaborone");
            }
        } else {
            Organisation org = new Organisation(other, name, id, number, address, password);
            if ("Cheque".equals(accType)) {
                new ChequeAccount(org, accNo, 0, "Gaborone");
            } else if ("Investment".equals(accType)) {
                new InvestmentAccount(org, accNo, 0, "Gaborone", 500);
            } else {
                new SavingsAccount(org, accNo, 0, "Gaborone");
            }
        }

    }

    // determines customer and account type
    public void forIndividual() {
        this.userType = "Individual";
    }

    public void forOrganisation() {
        this.userType = "Organisation";
    }

    public void forCheque() {
        this.accType = "Cheque";
    }

    public void forInvestment() {
        this.accType = "Investment";
    }

    public void forSavings() {
        this.accType = "Savings";
    }

    // generate account number
    public String makeAccNo(String name, String surname, String id) {
        String type;
        String accNo;

        if (this.userType.equals("Cheque")) {
            type = "1";
        } else if (this.userType.equals("Investment")) {
            type = "2";
        } else {
            type = "3";
        }

        accNo = "" + name.charAt(0) + surname.charAt(0) + type + id.substring(id.length() - 4);

        return accNo;
    }

}
