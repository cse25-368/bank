package boundary;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;
import java.lang.classfile.Label;

import javafx.scene.Node;

public class LoginBoundary extends Application{

   private LoginControl auth =  new LoginControl();
    private String userID;

public LoginBoundary(){}

public void start(Stage stage) throws Exception{

//load FXML file

Parent parent = FXMLLoader.load(getClass().getResource("login.fxml"));

//build scene graph

Scene scene = new Scene(parent);

//display window under scene graph

stage.setTitle("Astral Finance Home");
stage.setScene(scene);
stage.show();
}

public static void main(String[] args) {
    launch(args);
}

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
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("create.fxml")
        );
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
    void loginButtonListener(ActionEvent event) throws IOException {

         boolean valid = auth.login(userNameEntered.getText(), passwordEntered.getText());

    if(valid) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));
    Parent root = loader.load();

    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.getScene().setRoot(root);
    stage.show();
    } 
else{
errorMessage.setText("Invalid Credentials");
       
    } 
}

public String getUser(){
    userID =userNameEntered.getText();
    return userID;
}

}
    
