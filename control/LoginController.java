
public class LoginController {

    private CustomerDAO check = new CustomerDAO();

    // carry out login
    public boolean login(String id, String password) {

        boolean valid = check.authenticate(id, password);

        if (valid) {
            return true;

        }
        return false;
    }

}