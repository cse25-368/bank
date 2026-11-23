package gui.controller;

import dao.UserDAO;
import gui.controller.*;
import main.Tester;
//import core.model.Customer;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
//import model.Customer;

import java.io.IOException;

public class LoginControl {

    @FXML
    private Label introText, errorMessage, password, userName;

    @FXML
    private Button newAccountButton, cancelButton, loginButton;

    @FXML
    private PasswordField passwordEntered;

    @FXML
    private TextField userNameEntered;

    private Customer customer  = new Customer();

    @FXML
    void createNewAccount(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/gui/boundary/create.fxml"));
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
    void loginButtonListener(ActionEvent event) {
        // "accNoText" / "pass" - named differently from the @FXML Label field "password"
        // so the field is no longer shadowed.
        String accNoText = userNameEntered.getText().trim();
        String pass = passwordEntered.getText();

        if (accNoText.isEmpty() || pass.isEmpty()) {
            errorMessage.setText("Please enter your account number and password.");
            return;
        }

        Node source = (Node) event.getSource();
        errorMessage.setText("");
        loginButton.setDisable(true);

        // Database work runs off the JavaFX thread so the window doesn't freeze.
        Task<Customer> loginTask = new Task<>() {
            @Override
            protected Customer call() throws Exception {
                Tester dao = new Tester();
                Customer customer = dao.authenticate(accNoText, pass);
                if (customer != null) {
                    dao.loadAccounts(customer);   // previous info + all accounts
                }
                return customer;
            }
        };

        loginTask.setOnSucceeded(e -> {
            loginButton.setDisable(false);
            Customer customer = loginTask.getValue();

            if (customer == null) {
                errorMessage.setText("Incorrect username or password!\nPlease try again.");
                passwordEntered.clear();
                return;
            }

            try {
                showHome(source, customer);
            } catch (IOException ex) {
                ex.printStackTrace();
                errorMessage.setText("Login worked, but the home screen\ncould not be opened.");
            }
        });

        // Database unreachable / bad SQL: say so instead of "incorrect password".
        loginTask.setOnFailed(e -> {
            loginButton.setDisable(false);
            loginTask.getException().printStackTrace();
            errorMessage.setText("Could not reach the database.\nPlease try again later.");
        });

        Thread worker = new Thread(loginTask, "login-task");
        worker.setDaemon(true);
        worker.start();
    }

    private void showHome(Node source, Customer customer) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/gui/boundary/home.fxml"));
        Parent root = loader.load();

        // Hand the logged-in customer to the home screen.
        HomeController home = loader.getController();
        home.setCustomer(customer);

        Stage stage = (Stage) source.getScene().getWindow();
        stage.getScene().setRoot(root);
        stage.show();
    }
}
