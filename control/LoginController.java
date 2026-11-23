package control;

public class LoginControl {

 private CustomerDAO check =  new CustomerDAO();

    //carry out login
    public boolean login(String id, String password) {

     boolean valid = check.authenticate(id, password);

    if(valid) {
        return true;

    } 
        return false;
    }

   /* //individual 
    public String registerAcc(String surname, String name, String id, String number,
         String address, String password, double salary){

            boolean valid = check.createAccount(surname, name, id, number, address, password, Double.parseDouble(salary));
            return "IOU";
         }

//organisation
    public String registerAcc(String tradeName, String name, String id, String number,
         String address, String password, String email){

            boolean valid = check.createAccount(tradeName, name, id, number, address, password, email);
            return "IOU";
         }
*/
}/*String userName, String userSurname, String userId, String userNumber, String userPassword, 
        String userAddress, String userType){ */

        /*
        String surname, String name, String id, String number, String address, String password,
         double salary, Employer employer
        */
       /*
       String tradingName, String name, String id, String number, String address, String password, 
        String email) 
       */