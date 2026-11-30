
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

public class LoginBoundary extends Application {
    
    private LoginController auth = new LoginController();
   private String userID;
    /*private HomeController auths = new HomeController();
    private TransactionController trap = new TransactionController();
    */
    @FXML
    private Label introText, errorMessage, password, userName;

    @FXML
    private Button newAccountButton, cancelButton, loginButton;

    @FXML
    private PasswordField passwordEntered;

    @FXML
    private TextField userNameEntered;

 // load scene to registration form    
    @FXML
    void createNewAccount(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("create.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.show();
    }

// clear keyed in text
    @FXML
    void cancelButtonListener(ActionEvent event) {
      if (!userNameEntered.getText().isBlank() || !passwordEntered.getText().isBlank()){
        userNameEntered.clear();
        passwordEntered.clear();
      }
          
    }

// confirm authentication of customer to load homepage
    @FXML
    void loginButtonListener(ActionEvent event) throws IOException {
       /* auths.getUser(userNameEntered.getText());
        trap.getUser(userNameEntered.getText());*/ 
        boolean valid = auth.login(userNameEntered.getText(), passwordEntered.getText());
setUser(userNameEntered.getText());
        if (valid) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
            stage.show();
        } else {
            errorMessage.setText("Invalid Credentials");

        }
    }
    
// retrieves customer ID belonging to logged in user
    public String getUser() {
        
        return userID;
    }
    public void setUser(String name) {
        this.userID = name;
       
    }

        public void start(Stage stage) throws Exception {

        // load FXML file

        Parent parent = FXMLLoader.load(getClass().getResource("login.fxml"));

        // build scene graph

        Scene scene = new Scene(parent);

        // display window under scene graph

        stage.setTitle("Astral Finance Home");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
