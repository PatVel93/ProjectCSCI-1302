package ch14;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javafx.util.Duration;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneController implements Initializable {

    @FXML
    private Pane pane;
    @FXML
    private Label songLabel;
    @FXML
    private Button playButton, pauseButton, resetButton, previousButton, nextButton;
    @FXML
    private ComboBox<String> speedBox;
    @FXML
    private Slider volumeSlider;
    //this had to be changed from private ProgressBar songProgressBar; to allow Eimy's code to work
    @FXML
    private Slider songProgressBar;
    @FXML
    private ImageView imageView;
    @FXML
    public void goBackToMainMenu(ActionEvent event) throws IOException {
    	
    	stopPlayer();
    	
        Parent root = FXMLLoader.load(
            getClass().getResource("MainMenu.fxml")
        );

        Stage stage = (Stage)
            ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }
    

    private Media media;
    private MediaPlayer mediaPlayer;
    private File directory;
    private File[] files;
    private ArrayList<File> songs;
    private int songNumber;
    private final int[] speeds = {25, 50, 75, 100, 125, 150, 175, 200};
    private Timer timer;
    private TimerTask task;
    private boolean running;
    private boolean isPlay = true;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        songs = new ArrayList<File>();

        directory = new File("C:\\Users\\" +
            System.getProperty("user.name") + "\\Music");

        files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile() &&
                    file.getName().toLowerCase().endsWith(".mp3")) {
                    songs.add(file);
                }
            }
        }

        if (songs.isEmpty()) {
            System.out.println("No MP3 files found!");
            return;
        }

        // Print which file JavaFX is loading
        System.out.println("Loading: " + songs.get(songNumber).getName());

        media = new Media(songs.get(songNumber).toURI().toString());
        mediaPlayer = new MediaPlayer(media);
        /*Added this portion to account for when the song has been skipped so that it will
         * adjust the slider to the duration of the new song currently playing 
         */
        mediaPlayer.setOnReady(() -> {
            songProgressBar.setMax(media.getDuration().toSeconds());
            songProgressBar.setValue(0);
        });

        songLabel.setText(songs.get(songNumber).getName()
            .substring(0, songs.get(songNumber).getName().length() - 4));

    

        for (int i = 0; i < speeds.length; i++) {
            speedBox.getItems().add(Integer.toString(speeds[i]) + "%");
        }

        if (imageView != null) {
            Image image = new Image("icon.png");
            imageView.setImage(image);
        }

        speedBox.setOnAction(this::changeSpeed);

        volumeSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                mediaPlayer.setVolume(volumeSlider.getValue() * 0.01);//this will allow for the slider value to be implemented
            }

        });
      //Eimy's add ons
        //The Music Slider!
     // Eimy's add ons
     // The Music Slider!

     // Set the slider range based on the song duration
     mediaPlayer.setOnReady(() -> {
         songProgressBar.setMax(media.getDuration().toSeconds());
     });

     // Jump to a specific timestamp when dragged and released
     songProgressBar.valueChangingProperty().addListener(
         (obs, wasChanging, isChanging) -> {
             if (!isChanging && mediaPlayer != null) {
                 mediaPlayer.seek(
                     Duration.seconds(songProgressBar.getValue())
                 );
             }
         });

     // Jump to a specific timestamp when clicked
     songProgressBar.setOnMouseReleased(event -> {
         if (mediaPlayer != null) {
             mediaPlayer.seek(
                 Duration.seconds(songProgressBar.getValue())
             );
         }
     });
        
      //add a slider that can jump to a specific time stamp when dragged and released
      /*
        songProgressBar.valueChangingProperty().addListener((obs, wasChagning, isChanging) -> {
        	if(!isChanging && mediaPlayer != null) {
        		mediaPlayer.seek(Duration.seconds(songProgressBar.getValue()));
        	}
        });
*/
        //jump to a specific time stamp when the progress bar is clicked directly on the track
        songProgressBar.setOnMouseClicked(event -> {
        	if(mediaPlayer != null) {
        		mediaPlayer.seek(Duration.seconds(songProgressBar.getValue()));
        	}
        });
    }
    //this is a method to be able to stop the player from continuing to play
    public void stopPlayer() {

        cancelTimer();

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }

        isPlay = true;
    }
    
    public void browseMusic(ActionEvent event) {
        /*
            System.out.println("Browse button pressed");
            String location = JOptionPane.showInputDialog(null, "Please enter music location", "jMusic | Import Music", 1);
            directory = new File(location);
            files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    songs.add(file);
                }
            }
         */
        Window window = ((Node) (event.getSource())).getScene().getWindow();
        FileChooser fc = new FileChooser();
        FileChooser.ExtensionFilter ext = new FileChooser.ExtensionFilter("MP3 Files (.mp3)", "*.mp3");
        fc.getExtensionFilters().add(ext);
        File song = fc.showOpenDialog(window);
        event.consume();
        songs.add(song);
    }
    /*
     * Patti's Section changes 
     * added in imageUpload method 
     * text field for the user to pick the file path 
     * color picker with mouse on the album cover 
     */
    //this will allow for the file path to be inserted and looked for in the files 
    public static void imageUpload(String filePathString) {
    	Path path =Paths.get(filePathString);
    	if (Files.exists(path)) {
    		System.out.print("Album found: "+path.toAbsolutePath());
    	}
    	else {
    		System.out.println("Album not found in files: "+filePathString);
    	}
    }
    //handler for the mouse clicked on image will select the colors for background 
    
    public void colorPicker() {
    	
    }

    public void handleMedia() {
        if (isPlay) {
            beginTimer();
            changeSpeed(null);
            mediaPlayer.setVolume(volumeSlider.getValue() * 0.01);
            mediaPlayer.play();
            isPlay = false;
            pauseButton.setText("");
        } else {
            cancelTimer();
            mediaPlayer.pause();
            isPlay = true;
            pauseButton.setText("");
        }
    }

    public void resetMedia() {
        songProgressBar.setValue(0);
        mediaPlayer.seek(Duration.seconds(0));
    }

    public void previousMedia() {
        if (songNumber > 0) {
            songNumber--;
            mediaPlayer.stop();
            if (running) {
                cancelTimer();
            }
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName().substring(0, songs.get(songNumber).getName().length() - 4));
        } else {
            songNumber = songs.size() - 1;
            mediaPlayer.stop();
            if (running) {
                cancelTimer();
            }
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName().substring(0, songs.get(songNumber).getName().length() - 4));
        }
        handleMedia();
    }

    public void nextMedia() {
        if (songNumber < songs.size() - 1) {
            songNumber++;
            mediaPlayer.stop();
            if (running) {
                cancelTimer();
            }
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName().substring(0, songs.get(songNumber).getName().length() - 4));
        } else {
            songNumber = 0;
            mediaPlayer.stop();
            if (running) {
                cancelTimer();
            }
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName().substring(0, songs.get(songNumber).getName().length() - 4));
        }
        handleMedia();
    }

    public void changeSpeed(ActionEvent event) {
        if (speedBox.getValue() == null) {
            mediaPlayer.setRate(1);
        } else {
            mediaPlayer.setRate(Integer.parseInt(speedBox.getValue().substring(0, speedBox.getValue().length() - 1)) * 0.01);
        }
    }

    public void closeApp() {
        Platform.exit();
        System.exit(0);
    }

    public void beginTimer() {
        timer = new Timer();
        task = new TimerTask() {
            public void run() {
                running = true;

                double current = mediaPlayer.getCurrentTime().toSeconds();

                Platform.runLater(() -> {
                    if (!songProgressBar.isValueChanging()) {
                        songProgressBar.setValue(current);
                    }
                });
            }
        };
        timer.scheduleAtFixedRate(task, 0, 500);
    }
    /* Eimy's music bar uses the actual timestamp meanwhile the progressBar uses values
     * from 0 to 1, this new if statement should be able to prevent the timer from jumping to a spot 
     * without the user releasing the slider first 
     */
    public void cancelTimer() {
        running = false;
        if (timer != null) {
        	timer.cancel();
        }
    }
}
