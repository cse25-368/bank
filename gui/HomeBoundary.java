import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.Event;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HomeBoundary extends Application {

    private HomeController home;
    private String userId;

    @FXML
    private Label introText, historyLabel;
    @FXML
    private TextArea history;
    @FXML
    private Button nextScreen, historyBtn;
    @FXML
    private MenuItem chequeBalance, investmentBalance, savingsBalance, chequeAccNo, investmentAccNo, savingsAccNo;
    @FXML
    private MenuButton chequeMenu, investmentMenu, savingsMenu;

    public void init(String userId) {
        this.userId = userId;
        this.home = new HomeController(userId);
    }

    // display of balance of account type cheque
    @FXML
    void viewChequeMenu(Event event) {

        chequeBalance.setText("Balance: " + this.home.cheqBalance());
        chequeAccNo.setText("Account No: " + this.home.getAccNo("Cheque"));
    }

    // display of balance of account type investment
    @FXML
    void viewInvestmentMenu(Event event) {

        investmentBalance.setText("Balance: " + this.home.invBalance());
        investmentAccNo.setText("Account No: " + this.home.getAccNo("Investment"));
    }

    // display of balance of account type savings
    @FXML
    void viewSavingsMenu(Event event) {

        savingsBalance.setText("Balance: " + this.home.savBalance());
        savingsAccNo.setText("Account No: " + this.home.getAccNo("Savings"));
    }

    // display of transaction history for all account types
    @FXML
    void viewHistory(ActionEvent event) {
        historyLabel.setText("Transaction History for " + this.home.name());
        history.setText("\n\n" + this.home.history());
    }

    // load scene to deposit and withdraw funds from account types
    @FXML
    void nextScreen(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader( getClass().getResource("transaction.fxml"));
        Parent root = loader.load();

        TransactionBoundary transactionBoundary = loader.getController();
        transactionBoundary.init(userId);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.sizeToScene();   
        stage.show();
    }

    public void start(Stage stage) throws Exception {

        Parent parent = FXMLLoader.load(getClass().getResource("home.fxml"));

        Scene scene = new Scene(parent);

        stage.setTitle("Astral Finance Home");
        stage.setScene(scene);
        stage.sizeToScene();   
        stage.show();

    }

}