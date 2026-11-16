import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CreateAccountBoundary extends Application{

public void start(Stage stage) throws Exception{

//load FXML file

Parent parent = FXMLLoader.load(getClass().getResource("create.fxml"));

//build scene graph

Scene scene = new Scene(parent);

//display window under scene graph

stage.setTitle("Make a withdrawal transaction");
stage.setScene(scene);
stage.show();


}

public static void main(String[] args){  

//launch application method inherited from Application
launch(args);
}

}