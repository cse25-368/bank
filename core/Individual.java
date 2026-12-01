public class Individual extends Customer {

    private String surname;
    private double salary;
    private Employer employer;

    public Individual(String surname, String name, String id, String number, String address, String password, Employer employer) {
        
        super(name, id, number, address, password);

        this.surname = surname;
        this.employer = employer;
    }

    public Individual(String id) {
        super(id);
    }

    public Individual(String id, String password) {
        super(id, password);
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
        ;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(Employer salary) {
        this.salary = employer.getSalary();
    }

    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

    @Override
    public String toString() {
        String s = "Customer Information" +
                "\n\nName: " + getName() +
                "\nSurname: " + surname +
                "\nID: " + getId() +
                "\nAddress: " + getAddress() +
                "\nPhone Number: " + getNumber() +
                "\nEmployer: " + employer.getName() + "Salary: " + salary;
        return s;
    }

}
