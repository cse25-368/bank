public class Employer {

    private String name;
    private String contact;
    private double salary;

    public Employer(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toString() {
        String s = "Employer Information" +
                "\n\nName: " + name +
                "\nGross Salary: " + salary +
                "\nContact: " + contact;
        return s;
    }
}
