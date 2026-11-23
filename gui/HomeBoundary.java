package gui;

import java.lang.classfile.Label;

import control.HomeController;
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
    private Label chBalance, introText, saBalance, inBalance;

    @FXML
    private Pagination chHistory, inHistory, saHistory;

    @FXML
    private MenuItem chequeBalance, chequeHistory, investmentBalance, investmentHistory, savingsBalance, savingsHistory;
    
    @FXML
    void viewChequeBalance(ActionEvent event) {
home.cheqBalance();

chBalance.setText("Balance: "+ home);
    }

    @FXML
    void viewChequeHistory(ActionEvent event) {
 chHistory.setText("Transaction History for "+home.getId()+"\n"+home.cheqHistory());
    }

    @FXML
    void viewInvestmentBalance(ActionEvent event) {
home.invBalance();
inBalance.setText("Balance: "+home);
    }

    @FXML
    void viewInvestmentHistory(ActionEvent event) {
inHistory.setText("Transaction History for "+home.getId()+"\n"+home.invHistory());
    }

    @FXML
    void viewSavingsBalance(ActionEvent event) {
home.savBalance();
saBalance.setText("Balance: "+home);
    }

    @FXML
    void viewSavingsHistory(ActionEvent event) {
saHistory.setText("Transaction History for "+home.getId()+"\n"+home.savHistory());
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