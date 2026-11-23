//package core;

import java.util.ArrayList;
//import core.TransactionHistory;

abstract class Customer {
    private String name;
    private String id;
    private String number;
    private String address;
    private String password;
    //private String user;
private ArrayList<Customer> history = new ArrayList<>();
//private Account accNo;

    public Customer(String name, String id, String number, String address, String password){
this.name=name;
this.id=id;
this.number=number;
this.address=address;
this.password=password;
    }

public Customer(String id, String password){
    this.id=id;
    this.password=password;
}

public void addTransaction(String transaction, double amount){
   history.add((Customer)new TransactionHistory(transaction, amount));


}

public void printHistory(){
for (int i=1; i<history.size(); i++){
System.out.print(i);
}
}

/*
public Account getAccountNo() {
        return accountNo;
    }
*/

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
        String s="Customer Information"+"\n\nName: " + name +
          "\nID: " + id +
          "\nNumber: " + number + 
          "\nAddress: " + address+
          "\nCustomer History: " + history;
  return s;
    }
}