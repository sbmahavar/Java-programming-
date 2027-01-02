import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

public class ListListenerExample {
    public static void main(String[] args) {
        // Create an ObservableList
        ObservableList<String> names = FXCollections.observableArrayList();

        // Add a ListChangeListener to track modifications
        names.addListener((ListChangeListener<String>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    System.out.println("Added: " + change.getAddedSubList());
                }
                if (change.wasRemoved()) {
                    System.out.println("Removed: " + change.getRemoved());
                }
            }
        });

        // Modify the list
        names.add("Alice");
        names.add("Bob");
        names.remove("Alice");
    }
}
