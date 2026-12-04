package ch14;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class JMusic extends Application {

    @Override
    public void start(Stage stage) throws Exception {
    	Parent root = FXMLLoader.load(getClass().getResource("MainMenu.fxml"));
    	Scene scene = new Scene(root);
        

        stage.setTitle("jMusic Player - Main Menu");
        //if you have issues due to the image, the way to fix the issue is to download the image 
       //png from the github into the src to open the image file 
        Image icon = new Image("icon.png");
        stage.getIcons().add(icon);
        stage.setWidth(600);
        stage.setHeight(500);//Changed the height from 475 to 500
        stage.setResizable(false);

        stage.setScene(scene);
        stage.show();
        

        stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                Platform.exit();
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }

}
