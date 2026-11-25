import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;



public class HomeBoundary extends Application{

HomeController home = new HomeController();


    @FXML
    private Label chBalance, introText, saBalance, inBalance, historyLabel;

    @FXML 
    private Button nextScreen, previous;

    @FXML
    private Pagination history;

    @FXML
    private MenuItem chequeBalance, investmentBalance, savingsBalance;
    
    @FXML
    void viewChequeBalance(ActionEvent event) {
home.cheqBalance();

     chBalance.setText("Balance: "+ home);
    }

    @FXML
    void viewHistory(ActionEvent event) {
 historyLabel.setText("Transaction History for "+home.getId()+"\n\n"+home.history());
    }

    @FXML
    void viewInvestmentBalance(ActionEvent event) {
home.invBalance();
inBalance.setText("Balance: "+home);
    }


    @FXML
    void viewSavingsBalance(ActionEvent event) {
home.savBalance();
saBalance.setText("Balance: "+home);
    }

    
    @FXML
    void nextScreen(ActionEvent event)throws IOException { 
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("transaction.fxml")
        );
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.getScene().setRoot(root);
        stage.show();
    }

public void start(Stage stage) throws Exception{

//load FXML file

Parent parent = FXMLLoader.load(getClass().getResource("home.fxml"));

//build scene graph

Scene scene = new Scene(parent);

//display window under scene graph

stage.setTitle("Astral Finance");
stage.setScene(scene);
stage.show();


}

public static void main(String[] args){  

//launch application method inherited from Application
launch(args);
}

}