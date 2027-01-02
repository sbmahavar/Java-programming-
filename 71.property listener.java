import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PropertyListenerExample {
    public static void main(String args[]) {
        StringProperty name = new SimpleStringProperty("Bhakti");

        name.addListener((observable, oldValue, newValue) -> {
            System.out.println("Name changed from " + 
                oldValue + " to " + newValue);
        });

        name.set("Swati");
        name.set("Jyoti");
    }
}
