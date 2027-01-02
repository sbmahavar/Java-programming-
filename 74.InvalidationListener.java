import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.InvalidationListener;

public class InvalidationListenerExample {
    public static void main(String[] args) {
        SimpleDoubleProperty temperature = new SimpleDoubleProperty(25.0);

        InvalidationListener listener = observable -> {
            System.out.println("Temperature changed!");
        };

        temperature.addListener(listener);
        temperature.set(30.0);
    }
}
