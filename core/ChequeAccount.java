public class ChequeAccount extends Account {

    private Individual employer;
    private Individual indId;
    private Organisation orgId;

    public ChequeAccount(Customer id) {
        super(id);
    }

    public ChequeAccount(Individual employer, Customer id, String accountNo, double balance, String branchName) {
        super(id, accountNo, balance, branchName);
        this.indId = (Individual) id;
        this.employer = employer;
    }

    public ChequeAccount(Customer id, String accountNo, double balance, String branchName) {
        super(id, accountNo, balance, branchName);
        this.orgId = (Organisation) id;
    }

    /*
     ** maybe take to Employer??????????
     * public void salaryDeposit(){
     * LocalDate today=LocalDate.now();
     * 
     * if(today.getDayOfMonth() == 28){
     * setBalance(getBalance() + indId.getSalary());
     * indId.addTransaction("Salary", indId.getSalary());
     * }
     * }
     */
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

    public void withdraw(double amount) {

        if (getBalance() >= amount) {

            setBalance(getBalance() - amount);
            if (getHolderType().equals("Individual")) {
                indId.addTransaction("Withdraw", amount);

            } else {
                orgId.addTransaction("Withdraw", amount);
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