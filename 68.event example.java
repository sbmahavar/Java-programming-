import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class EventExamples extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a button
        Button button = new Button("Click Me");

        // Handle button click event using a Lambda expression
        button.setOnAction(event -> {
            System.out.println("Button clicked!");
        });

        // Add button to the layout pane
        StackPane root = new StackPane(button);
        
        // Create the scene with width 300 and height 200
        Scene scene = new Scene(root, 300, 200);

        // Configure and show the primary stage (window)
        primaryStage.setTitle("Event And Event Source Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
