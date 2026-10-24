import java.util.ArrayList;

abstract class Customer {
    private String name;
    private String id;
    private String number;
    private String address;
    private String password;
private ArrayList<TransactionHistory> transactions;
private String individualID;
private String organisationID;

    public Customer(String name, String id, String number, String address, String password, String individualID, String organisationID){
this.name=name;
this.id=id;
this.number=number;
this.address=address;
this.password=password;
this.individualID=individualID;
    }

    public Customer(String name, String id, String number, String address, String password, String organisationID){
this.name=name;
this.id=id;
this.number=number;
this.address=address;
this.password=password;
this.organisationID=organisationID;
    }


    public Customer(String number, String password) {
        this.number = number;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
    
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String toString(){
        String s="Customer Information"+"\nName: " + name +
          "\nID: " + id +
          "\nNumber: " + number + 
          "\nAddress: " + address;
  return s;
    }
}