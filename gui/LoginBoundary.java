
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

public class LoginBoundary extends Application {

    private LoginController authenticate = new LoginController();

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

        FXMLLoader loader = new FXMLLoader(getClass().getResource("create.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.sizeToScene();   
        stage.show();
    }

    // clear keyed in text
    @FXML
    void cancelButtonListener(ActionEvent event) {

        if (!userNameEntered.getText().isBlank() || !passwordEntered.getText().isBlank()) {
            userNameEntered.clear();
            passwordEntered.clear();
        }

    }

    // confirm authentication of customer to load homepage
    @FXML
    void loginButtonListener(ActionEvent event) throws IOException {

        String name = userNameEntered.getText();
        boolean valid = authenticate.login(userNameEntered.getText().trim(), passwordEntered.getText().trim());

        if (valid) {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));
            Parent root = loader.load();

            HomeBoundary homeBoundary = loader.getController();
            homeBoundary.init(name);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Astral Finance Home");
            stage.getScene().setRoot(root);
            stage.sizeToScene();
            stage.show();
            
        } else {
            errorMessage.setText("Invalid Credentials");

        }
    }

    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("login.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Astral Finance");
        stage.setScene(scene);
        stage.sizeToScene();   
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
