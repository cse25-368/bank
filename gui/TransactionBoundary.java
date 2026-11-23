package gui.boundary;

import java.lang.classfile.Label;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
 import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TransactionBoundary extends Application{

    TransactionController trans = new TransactionController();

    @FXML
    private Button cancelButton, cancelButton1, confirmButton, confirmButton1;
   
    @FXML 
    private Label amountLabel;
    
    @FXML
    private TextField withdrawAmount, depositAmount;

    @FXML
    void cancelButtonDeposit(ActionEvent event) {
 depositAmount.clear();
    }

    @FXML
    void cancelButtonWithdraw(ActionEvent event) {
 withdrawAmount.clear();
    }

    @FXML
    void makeDeposit(ActionEvent event) {   
        trans.confirmDeposit(Double.parseDouble(depositAmount.getText()));
    }

    @FXML
    void makeWithdrawal(ActionEvent event) {
        trans.confirmWithdraw(Double.parseDouble(withdrawAmount.getText()));
    }

public void start(Stage stage) throws Exception{

//load FXML file

Parent parent = FXMLLoader.load(getClass().getResource("transaction.fxml"));

//build scene graph

Scene scene = new Scene(parent);

//display window under scene graph

stage.setTitle("Transaction Page");
stage.setScene(scene);
stage.show();


}

public static void main(String[] args){  

//launch application method inherited from Application
launch(args);
}

}