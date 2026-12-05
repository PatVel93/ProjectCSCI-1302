
package ch14;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class CustomPlayerController extends SceneController{

    @FXML
    private ImageView backgroundImage;

    public void setBackgroundImage(Image image) {
        backgroundImage.setImage(image);
    }

    @FXML
  //this method will allow us to go back to the last scene
    public void goBack(ActionEvent event) throws IOException {
    	stopPlayer();
        System.out.println("Back button pressed");

        Parent root = FXMLLoader.load(
            getClass().getResource("CustomizePlayer.fxml")
        );

        Stage stage = (Stage)
            ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("jMusic Player - Customize");
        stage.show();
    }
}
