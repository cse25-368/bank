import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class LoginController {

    @FXML
    private Label introText, errorMessage, password, userName;

    @FXML
    private Button newAccountButton, cancelButton, loginButton;

    @FXML
    private PasswordField passwordEntered;

    @FXML
    private TextField userNameEntered;

//data access object 'f' should be database file
File f = new File("Tester.csv"); 
    private String currentUser;

        @FXML
public void initialize(){}

   @FXML
    void createNewAccount(ActionEvent event) {
CreateAccountBoundary accBound = new CreateAccountBoundary();
accBound.start(scene);
    }

    @FXML
    void cancelButtonListener(ActionEvent event) {
//delete evrything
    }

    @FXML
    /*void loginButtonListener(ActionEvent event) {
String pass = passwordEntered.getText();
String user = userNameEntered.getText();

Account check = new Account(user, pass);

     if (check.findUser(user) && check.verifyPassword(pass)) {

        //take to next scene
//HomeCustomerBoundary nextView = new HomeCustomerBoundary();
//nextView.setScene();
    } 
else {
        errorMessage.setText("Incorrect username or password!"+"\nPlease try again.");
    }
    }
*/
public boolean findUser(String username) {
        try (Scanner scanner = new Scanner(f)) {

            scanner.nextLine(); // skip header

            while (scanner.hasNextLine()) {
                 String line = scanner.nextLine();
            String[] data = line.split(",");

                if (data[0].equals(username)) {
                    currentUser = username;
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean verifyPassword(String password) {
        try (Scanner scanner = new Scanner(f)) {

            scanner.nextLine(); // skip header

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
            String[] data = line.split(",");

                if (data[0].equals(currentUser) && data[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}



