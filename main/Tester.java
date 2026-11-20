package main;

import dao.UserDAO;

public class Tester {
   
    private UserDAO check;
    
    public boolean fromController(String userName, String passWord){
    
    if (check.findUser(userName) && check.verifyPassword(passWord)){return true;
    } else {return false;}
    
    }


}



