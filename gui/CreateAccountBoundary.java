import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CreateAccountBoundary {

CreateAccountController create = new CreateAccountController();

    @FXML
    private TextField address, id, name, number, password, surname, other;

    @FXML
    private Label addressLabel, idLabel, introText, nameLabel, numberLabel, passwordLabel, surnameLabel, error1, error2, extra;

    @FXML
    private RadioButton individual, investment, cheque, organisation, savings;
 
    @FXML
    void accountType(ActionEvent event) {
if (cheque.isSelected()){
create.forCheque();
} else if(investment.isSelected()){
create.forInvestment();
} else if(savings.isSelected()){
create.forSavings();
} else{
error2.setText("Please select an option!");
}
    }

    @FXML
    void newAccount(ActionEvent event) {
	create.register(id.getText(), name.getText(), surname.getText(), number.getText(), address.getText(), password.getText(), other.getText());
    }

      // @FXML id, name, surname, number, address, password
    void userType(ActionEvent event) {
if (individual.isSelected()){
create.forIndividual();
} else if(organisation.isSelected){create.forOrganisation();
} else{error1.setText("Please select an option!");
}
    }

}
