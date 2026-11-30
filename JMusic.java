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
    //	Parent root = FXMLLoader.load(getClass().getResource("Scene.fxml"));
        Scene scene = new Scene(root);
        
        
        stage.setTitle("jMusic Player - Main Menu");
        
       /* var appIconStream = getClass().getResourceAsStream("icon.png");
        if(appIconStream != null) {
        	stage.getIcons().add(new Image(appIconStream));
        }
      */
        
        stage.setWidth(600);
        stage.setHeight(500);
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

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

}
