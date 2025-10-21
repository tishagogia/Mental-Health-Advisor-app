import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.util.ArrayList;

public class MoodTracker extends Application {
    private ArrayList<String> happySongs = new ArrayList<>();
    private ArrayList<String> sadSongs = new ArrayList<>();
    private ArrayList<String> angrySongs = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Mood Tracker");

        // Initialize song lists
        happySongs.add("audio/happy1.mp3");
        happySongs.add("audio/happy2.mp3");
        happySongs.add("audio/happy3.mp3");

        sadSongs.add("audio/sad1.mp3");
        sadSongs.add("audio/sad2.mp3");
        sadSongs.add("audio/sad3.mp3");

        angrySongs.add("audio/angry1.mp3");
        angrySongs.add("audio/angry2.mp3");
        angrySongs.add("audio/angry3.mp3");

        // Layout setup
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #ADD8E6;"); // Light blue background color

        Label moodLabel = new Label("Select Your Mood:");
        ComboBox<String> moodComboBox = new ComboBox<>();
        moodComboBox.getItems().addAll("Happy", "Sad", "Angry");

        Button saveButton = new Button("Save Mood");
        TextArea moodListArea = new TextArea();
        moodListArea.setEditable(false);
        moodListArea.setPrefHeight(100);

        saveButton.setOnAction(e -> {
            String selectedMood = moodComboBox.getValue();
            handleMoodSelection(selectedMood);
        });

        layout.getChildren().addAll(moodLabel, moodComboBox, saveButton, moodListArea);

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleMoodSelection(String mood) {
        if (mood == null) {
            return; // No mood selected
        }

        switch (mood) {
            case "Happy":
                showHappyMessage();
                break;
            case "Sad":
                showSongList(sadSongs, "Songs to Cheer You Up", "images/sad.png");
                break;
            case "Angry":
                showSongList(angrySongs, "Songs to Calm You Down", "images/angry.png");
                break;
        }
    }

    private void showHappyMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Mood Information");
        alert.setHeaderText(null);
        alert.setContentText("We're happy to see you happy!");
        alert.showAndWait();
    }

    private void showSongList(ArrayList<String> songs, String title, String imagePath) {
        Stage songStage = new Stage();
        songStage.setTitle(title);

        VBox songLayout = new VBox(10);
        songLayout.setAlignment(Pos.CENTER);
        songLayout.setPadding(new Insets(10));
        
        ImageView imageView;
        
        // Load image from resource path
        try {
            imageView = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
            imageView.setFitWidth(200);
            imageView.setFitHeight(200);
            songLayout.getChildren().add(imageView);
        } catch (Exception e) {
            System.err.println("Image not found: " + imagePath);
        }

        for (String song : songs) {
            Button songButton = new Button(new File(song).getName());
            songButton.setOnAction(e -> playSong(song));
            songLayout.getChildren().add(songButton);
        }

        Scene scene = new Scene(songLayout, 400, 300);
        songStage.setScene(scene);
        songStage.show();
    }

    private void playSong(String songPath) {
        // Create a Media object
        Media media = new Media(new File(songPath).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        mediaPlayer.play();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Now Playing");
        alert.setHeaderText(null);
        alert.setContentText("Playing: " + new File(songPath).getName());
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
