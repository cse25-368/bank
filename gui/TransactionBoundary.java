
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TransactionBoundary extends Application {

    TransactionController transaction;
    private String userId;

    @FXML
    private Button cancelButton, cancelButton1, confirmButton, confirmButton1;
    @FXML
    private Label amountLabel, instruction, error, error1;
    @FXML
    private TextField withdrawAmount, depositAmount;
    @FXML
    private ChoiceBox<String> depositAccountChoiceBox, withdrawAccountChoiceBox;

    @FXML
    public void initialize() {

        depositAccountChoiceBox.getItems().addAll("Cheque", "Savings", "Investment");
        withdrawAccountChoiceBox.getItems().addAll("Cheque", "Investment");
    }

    public void init(String userId) {
        this.userId = userId;
        this.transaction = new TransactionController(userId);
    }

    @FXML
    void previousScreen(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("home.fxml"));
        Parent root = loader.load();

        HomeBoundary homeBoundary = loader.getController();
        homeBoundary.init(userId);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.sizeToScene();   
        stage.show();
    }

    // clear keyed in input
    @FXML
    void cancelButtonDeposit(ActionEvent event) {

        depositAmount.clear();
        depositAccountChoiceBox.setValue(null);
    }

    @FXML
    void cancelButtonWithdraw(ActionEvent event) {

        withdrawAmount.clear();
        withdrawAccountChoiceBox.setValue(null);
    }

    // processes input taken
    @FXML
    void makeDeposit(ActionEvent event) {

        String type = depositAccountChoiceBox.getValue();

        if (type == null) {
            amountLabel.setText("Please select an account type");
            return;
        }
        try {
           
            transaction.confirmDeposit(type, Double.parseDouble(depositAmount.getText()));

            depositAmount.clear();
            depositAccountChoiceBox.setValue(null);

        } catch (NumberFormatException e) {

            error.setText("Please enter a valid amount");
        }

    }

    @FXML
    void makeWithdrawal(ActionEvent event) {

        String type = withdrawAccountChoiceBox.getValue();

        if (type == null) {

            amountLabel.setText("Please select an account type");
            return;
        }
        try {
            
            transaction.confirmWithdrawal(type, Double.parseDouble(withdrawAmount.getText()));
            withdrawAmount.clear();
            withdrawAccountChoiceBox.setValue(null);

        } catch (NumberFormatException e) {
            
            error1.setText("Please enter a valid amount");
        }
    }

    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("transaction.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Transaction Page");
        stage.setScene(scene);
        stage.sizeToScene();   
        stage.show();

    }

}