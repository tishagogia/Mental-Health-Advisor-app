import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LoginForm extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Login Form");

        // Create UI elements
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(8);
        grid.setHgap(10);

        Label userLabel = new Label("Username:");
        GridPane.setConstraints(userLabel, 0, 0);
        
        TextField userText = new TextField();
        GridPane.setConstraints(userText, 1, 0);
        
        Label passwordLabel = new Label("Password:");
        GridPane.setConstraints(passwordLabel, 0, 1);
        
        PasswordField passwordText = new PasswordField();
        GridPane.setConstraints(passwordText, 1, 1);
        
        Button loginButton = new Button("Login");
        GridPane.setConstraints(loginButton, 1, 2);

        // Add button action
        loginButton.setOnAction(e -> {
            primaryStage.close();
            new WelcomePage().start(new Stage());
        });

        grid.getChildren().addAll(userLabel, userText, passwordLabel, passwordText, loginButton);
        Scene scene = new Scene(grid, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
