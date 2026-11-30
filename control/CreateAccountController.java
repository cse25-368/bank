
public class CreateAccountController {

    private String userType;
    private String accType;
    private String accNo;
    private CustomerDAO registerCustomer = new CustomerDAO();
    private AccountDAO registerAccount = new AccountDAO();

    // assigns customer type
    public void defineCustomerType(String type) {
        this.userType = type;
    }

    // assigns account type
    public void defineAccountType(String type) {
        this.accType = type;
    }

    public void register(String id, String name, String surname, String number, String address, String password,
            String other) {

        accNo = generateAccNo(name, surname, id);

        // instantiation of customer type
        if ("Individual".equals(this.userType)) {

            Employer emp = new Employer(other, "01234567");
            Individual in = new Individual(surname, name, id, number, address, password, emp);

            if ("Cheque".equals(this.accType)) {
                new ChequeAccount(in, in, accNo, 0, "Gaborone");
            } else if ("Investment".equals(this.accType)) {
                new InvestmentAccount(in, accNo, 0, "Gaborone", 500);
            } else {
                new SavingsAccount(in, accNo, 0, "Gaborone");
            }

        } else {
            Organisation org = new Organisation(other, name, id, number, address, password);

            if ("Cheque".equals(this.accType)) {
                new ChequeAccount(org, accNo, 0, "Gaborone");
            } else if ("Investment".equals(this.accType)) {
                new InvestmentAccount(org, accNo, 0, "Gaborone", 500);
            } else {
                new SavingsAccount(org, accNo, 0, "Gaborone");
            }
        }

        // insert new customer record
        registerCustomer.registerCustomer(id, this.userType, password, name, surname, number, address, other);

        // insert new account record
        registerAccount.createAccount(accNo, id, this.accType, "Gaborone", 0);

    }

    // generates an account number for customer
    public String generateAccNo(String name, String surname, String id) {
        String type;
        String accNo;

        if (this.accType.equals("Cheque")) {
            type = "1";
        } else if (this.accType.equals("Investment")) {
            type = "2";
        } else {
            type = "3";
        }

        accNo = "" + name.charAt(0) + surname.charAt(0) + type + id.substring(id.length() - 4);

        return accNo;
    }

}
