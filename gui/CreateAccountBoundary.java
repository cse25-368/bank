
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class CreateAccountBoundary {

    CreateAccountController create = new CreateAccountController();

    @FXML
    private TextField address, id, name, number, password, surname, other;

    @FXML
    private Label addressLabel, idLabel, introText, nameLabel, numberLabel, passwordLabel, surnameLabel, error1, error2,
            extra;

    @FXML
    private RadioButton individual, investment, cheque, organisation, savings;

    @FXML
    private Button previous, save;

    // determining account type
    @FXML
    void accountType(ActionEvent event) {
        if (cheque.isSelected()) {
            create.forCheque();
        } else if (investment.isSelected()) {
            create.forInvestment();
        } else if (savings.isSelected()) {
            create.forSavings();
        } else {
            error2.setText("Please select an option!");
        }
    }

    // create new account for a customer
    @FXML
    void newAccount(ActionEvent event) {
        create.register(id.getText(), name.getText(), surname.getText(), number.getText(), address.getText(),
                password.getText(), other.getText());
    }

    // determining customer type 
    void userType(ActionEvent event) {
        if (individual.isSelected()) {
            create.forIndividual();
        } else if (organisation.isSelected()) {
            create.forOrganisation();
        } else {
            error1.setText("Please select an option!");
        }

    }

    // load previous scene 
    @FXML
    void previousScreen(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("login.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.show();
    }

}
