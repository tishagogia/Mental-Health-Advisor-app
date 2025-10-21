import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class WelcomePage extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Welcome Page");

        Label welcomeLabel = new Label("Welcome to the Mood Tracker!");
        Button nextButton = new Button("Proceed to Mood Tracker");

        nextButton.setOnAction(e -> {
            primaryStage.close();
            new MoodTracker().start(new Stage());
        });

        FlowPane layout = new FlowPane();
        layout.getChildren().addAll(welcomeLabel, nextButton);
        
        Scene scene = new Scene(layout, 300, 150);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
