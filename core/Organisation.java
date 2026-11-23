package core;

public class Organisation extends Customer {
    
    private String tradingName;
    //private String email;
       
     public Organisation(String tradingName, String name, String id, String number, String address, String password, 
        String email) {
super(name, id, number, address, password);
this.tradingName=tradingName;
//this.email=email;

}

public Organisation(String id, String password) {
    super(id, password);
}


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTradingName() {
        return tradingName;
    }

    public void setTradingName(String tradingName) {
        this.tradingName = tradingName;
    }

@Override 
public String toString(){
String s="Customer Information" + 
"\n\nName: "+getName()+
"\nTradingName: "+tradingName +
"\nID: "+getId()+
"\nAddress: "+getAddress()+
"\nPhone Number: "+getNumber();
//"\nEmail: "+email;
return s;
}

}
