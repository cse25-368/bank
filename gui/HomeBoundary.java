import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HomeBoundary extends Application {

    private HomeController home;
    private String userId;

    @FXML
    private Label chBalance, introText, saBalance, inBalance, historyLabel;
    @FXML
    private TextArea history;
    @FXML
    private Button nextScreen, historyBtn;
    @FXML
    private MenuItem chequeBalance, investmentBalance, savingsBalance;

    public void init(String userId) {
        this.userId = userId;
        this.home = new HomeController(userId);
    }

    // display of balance of account type cheque
    @FXML
    void viewChequeBalance(ActionEvent event) {

        chBalance.setText("Balance: " + home.cheqBalance());
    }

    // display of balance of account type investment
    @FXML
    void viewInvestmentBalance(ActionEvent event) {

        inBalance.setText("Balance: " + home.invBalance());
    }

    // display of balance of account type savings
    @FXML
    void viewSavingsBalance(ActionEvent event) {

        saBalance.setText("Balance: " + home.savBalance());
    }

    // display of transaction history for all account types
    @FXML
    void viewHistory(ActionEvent event) {
        historyLabel.setText("Transaction History for " + home.getId());
        history.setText("\n\n" + home.history());
    }

    // load scene to deposit and withdraw funds from account types
    @FXML
    void nextScreen(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("transaction.fxml"));
        Parent root = loader.load();

        TransactionBoundary transactionBoundary = loader.getController();
        transactionBoundary.init(userId);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.show();
    }

    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("home.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Astral Finance");
        stage.setScene(scene);
        stage.show();

    }

}