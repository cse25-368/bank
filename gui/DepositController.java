import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DepositController {

    @FXML
    private Label amountLabel, outputLabel;

    @FXML
    private Button cancelDepositButton, depositButton;

    @FXML
    private TextField depositAmount;

    @FXML
    void cancelDepositButtonListener(ActionEvent event) {
//delete everything
    }

    @FXML
public void initialize(){}

    @FXML
    void depositButtonListener(ActionEvent event) {
String str = depositAmount.getText();

double deposit = Double.parseDouble(str);
 Account acc = new Account();
acc.deposit(deposit);

outputLabel.setText("P"+str +"has been deposited into your account.");
    }

}







