import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label; // Optional if needed later, currently unused
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class MouseEventExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a circle with radius 50 and light blue fill
        Circle circle = new Circle(50, Color.LIGHTBLUE);

        // Handle mouse click event
        circle.setOnMouseClicked(e -> System.out.println("Circle clicked"));

        // Handle mouse hover (enter) event
        circle.setOnMouseEntered(e -> circle.setFill(Color.GREEN));

        // Handle mouse exit event
        circle.setOnMouseExited(e -> circle.setFill(Color.LIGHTBLUE));

        // Add the circle to a layout pane and create the scene
        StackPane root = new StackPane(circle);
        Scene scene = new Scene(root, 400, 400);

        // Configure and display the stage
        primaryStage.setTitle("Mouse Event Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
