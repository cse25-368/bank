public class Individual extends Customer{
    private String individualID;
    private String surname;
    private double salary;
private Employer employer;

    public Individual(String name, String id, String number, String address, String password, String individualID, String surname, double salary,
         Employer employer){
super(name, id, number, address, password);
this.individualID=individualID;
 this.surname = surname;
this.salary=salary;
        this.employer = employer;
}

    public String getIndividualID() {
        return individualID;
    }

    public void setIndividualID(String individualID) {
        this.individualID = individualID;
    }

    public String getSurname() {
        return surname;
    }

public void setSurname(String surname) {
        this.surname= surname;;
    }

    public double getSalary() {
        return salary;
    }

    
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

@Override 
public String toString(){
String s="Customer Information" + "\n\nName: "+getName()+"\nSurname: "+getSurname()+
"\nID: "+getId()+"\nIndividual ID: "+getIndividualID()+
"\nAddress: "+getAddress()+"\nPhone Number: "+getNumber()+"\nSalary: "+getSalary();
return s;
}

}
