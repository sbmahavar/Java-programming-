import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;

public class ChangeListenerExample {
    public static void main(String[] args) {
        SimpleIntegerProperty number = new SimpleIntegerProperty(10);

        ChangeListener<Number> listener = (observable, oldValue, newValue) -> {
            System.out.println("Number changed from " + oldValue + " to " + newValue);
        };

        number.addListener(listener);
        number.set(20);
    }
}
