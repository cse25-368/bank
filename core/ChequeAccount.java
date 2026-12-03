public class ChequeAccount extends Account {

    private Individual employer;
    private Individual individual;
    private Organisation organisation;

    public ChequeAccount(Customer customer) {
        super(customer);
    }

    public ChequeAccount(Customer customer, String accountNo, double balance) {

        super(customer, accountNo, balance);
    }

    public ChequeAccount(Individual employer, Customer customer, String accountNo, double balance, String branchName) {
        super(customer, accountNo, balance, branchName);
        this.individual = (Individual)getCustomer();
        this.employer = employer;
    }

    public ChequeAccount(Customer customer, String accountNo, double balance, String branchName) {
        super(customer, accountNo, balance, branchName);
        this.organisation = (Organisation) getCustomer();
    }

    public boolean isIndividual() {
        return individual != null;
    }

    public boolean isOrganisation() {
        return organisation != null;
    }

    public String getHolderType() {
        if (isIndividual()) {
            return "Individual";
        } else {
            return "Organisation";
        }
    }

    public void withdraw(double amount) {

        if (getBalance() >= amount) {

            setBalance(getBalance() - amount);
            if (getHolderType().equals("Individual")) {
                addTransaction("Withdraw", amount);

            } else {
                addTransaction("Withdraw", amount);
            }

        } else {
            System.out.println("ERROR: Insufficient funds!");
        }

    }

    @Override
    public String toString() {
        String p = "\nEmployer: " + employer.getName();

        String s = "Customer Information" +
                "\nCustomer ID: " + getCustomer().getId() +
                "\n\nAccount Number: " + getAccountNo() +
                "\nBalance: " + getBalance() +
                "\nAccount Type: Cheque" +
                "\nBranch Name: " + getBranchName();

        if (isIndividual()) {
            s = s + p;
        }
        return s;
    }

}