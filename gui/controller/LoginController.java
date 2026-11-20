package controller;

import main.Tester;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;

public class LoginController{

    @FXML
    private Label introText, errorMessage, password, userName;

    @FXML
    private Button newAccountButton, cancelButton, loginButton;

    @FXML
    private PasswordField passwordEntered;

    @FXML
    private TextField userNameEntered;

   @FXML
void createNewAccount(ActionEvent event) throws IOException {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("create.fxml"));
    Parent root = loader.load();

    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.getScene().setRoot(root);
    stage.show();
}

    @FXML
    void cancelButtonListener(ActionEvent event) {
       userNameEntered.clear();
       passwordEntered.clear();
    }

    @FXML
    void loginButtonListener(ActionEvent event)throws IOException{

String password = passwordEntered.getText();
String username = userNameEntered.getText();

Tester test = new Tester();

     if (test.fromController(username, password)) {

FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));
    Parent root = loader.load();

    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.getScene().setRoot(root);
    } 
else {
        errorMessage.setText("Incorrect username or password!"+"\nPlease try again.");
    }
    
}

}



