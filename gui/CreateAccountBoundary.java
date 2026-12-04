
import java.io.IOException;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class CreateAccountBoundary {

    CreateAccountController create = new CreateAccountController();

    @FXML
    private ToggleGroup accountType, customerType;
    @FXML
    private TextField address, id, name, number, password, surname, other;
    @FXML
    private Label addressLabel, idLabel, introText, nameLabel, numberLabel, passwordLabel, surnameLabel, error1, error2,
            extra;
    @FXML
    private RadioButton individual, investment, cheque, organisation, savings;
    @FXML
    private Button previous, save;

    private List<TextInputControl> textFields;

    @FXML
    public void initialize() {
        textFields = List.of(address, id, name, number, password, surname, other);
    }

    // determining account type
    @FXML
    void accountType(ActionEvent event) {
        String type = "";
        if (cheque.isSelected()) {
            type = "Cheque";
        } else if (investment.isSelected()) {
            type = "Investment";
        } else if (savings.isSelected()) {
            type = "Savings";
        } else {
            error2.setText("Please select an option!");
        }
        create.defineAccountType(type);
    }

    // create new account for a customer
    @FXML
    void newAccount(ActionEvent event) {

        create.register(id.getText(), name.getText(), surname.getText(), number.getText(), address.getText(),
                password.getText(), other.getText());

        textFields.forEach(TextInputControl::clear);
    }

    @FXML
    void userType(ActionEvent event) {

        String type = "";
        if (individual.isSelected()) {
            type = "Individual";
        } else if (organisation.isSelected()) {
            type = "Organisation";
        } else {
            error1.setText("Please select an option!");
        }
        create.defineCustomerType(type);
    }

    // load previous scene
    @FXML
    void previousScreen(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));

        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.sizeToScene();
        stage.show();
    }

    @FXML
    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("home.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Astral Finance");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

}
