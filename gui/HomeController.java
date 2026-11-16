import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Pagination;

public class HomeController {

    @FXML
    private Label chBalance, introText, saBalance, invBalance;

    @FXML
    private Pagination chHistory, invHistory, saHistory;

    @FXML
    private MenuItem chequeBalance, chequeHistory, investmentBalance, investmentHistory, savingsBalance, savingsHistory;

        @FXML
public void initialize(){}

    @FXML
    void viewChequeBalance(ActionEvent event) {
 ChequeAccount cacc = new ChequeAccount();

chBalance.setText("Balance: "+cacc.getBalance());
    }

    @FXML
    void viewChequeHistory(ActionEvent event) {
 ChequeAccount cacc = new ChequeAccount();

chHistory.setText("Transaction History for "+cacc.getId()+"\n"+cacc.getHistory());
    }

    @FXML
    void viewInvestmentBalance(ActionEvent event) {
 InvestmentAccount iacc = new InvestmentAccount();

invBalance.setText("Balance: "+iacc.getBalance());
    }

    @FXML
    void viewInvestmentHistory(ActionEvent event) {
 InvestmentAccount iacc = new InvestmentAccount();

invHistory.setText("Transaction History for "+iacc.getId()+"\n"+iacc.getHistory());
    }

    @FXML
    void viewSavingsBalance(ActionEvent event) {
 SavingsAccount sacc = new SavingsAccount();

saBalance.setText("Balance: "+sacc.getBalance());
    }

    @FXML
    void viewSavingsHistory(ActionEvent event) {
 SavingsAccount sacc = new SavingsAccount();

saHistory.setText("Transaction History for "+sacc.getId()+"\n"+sacc.getHistory());
    }

}
