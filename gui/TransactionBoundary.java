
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
    private Label amountLabel;
    @FXML
    private TextField withdrawAmount, depositAmount;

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
        stage.show();
    }

    // clear keyed in input
    @FXML
    void cancelButtonDeposit(ActionEvent event) {
        depositAmount.clear();
    }

    @FXML
    void cancelButtonWithdraw(ActionEvent event) {
        withdrawAmount.clear();
    }

    // processes input taken
    @FXML
    void makeDeposit(ActionEvent event) {
        transaction.confirmDeposit(Double.parseDouble(depositAmount.getText()));
    }

    @FXML
    void makeWithdrawal(ActionEvent event) {
        transaction.confirmWithdrawal(Double.parseDouble(withdrawAmount.getText()));
    }

    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("transaction.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Transaction Page");
        stage.setScene(scene);
        stage.show();

    }

}