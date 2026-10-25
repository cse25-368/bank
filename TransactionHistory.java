import java.time.LocalTime;
import java.time.LocalDate;

public class TransactionHistory{

private String transaction;
private LocalDate date;
private LocalTime time;
private double amount;

public TransactionHistory(String transaction, double amount){

this.transaction=transaction;
this.date=LocalDate.now();
this.time=LocalTime.now();
this.amount=amount;

}

public String getTransaction(){
return transaction;
}

public void setTransaction(String transaction){
this.transaction=transaction;
}

public LocalDate getDate(){
return date;
}

public void setDate(){
LocalDate date = LocalDate.now();
this.date=date;
}

public LocalTime getTime(){
return time;
}

public void setTime(){
LocalTime time = LocalTime.now();
this.time=time;
}

public double getAmount(){
return amount;
}

public void setAmount(double amount){
this.amount=amount;
}

public String toString(){
String s= /*"Customer Names: "+name+" "+surname+*/ "\nTransaction: "+ transaction+ "\nDate: "+date+ "\nTime: "+time;
return s;
}

}