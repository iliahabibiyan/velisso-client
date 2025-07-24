package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.RestaurantModel;

import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

/**
 * Controller for browsing available restaurants.
 * Provides restaurant search and category filtering.
 *
 * @author Ilia
 */
public class BrowseRestaurantsController implements Initializable {

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private ListView<RestaurantModel> restaurantListView;

    private final ObservableList<RestaurantModel> masterList = FXCollections.observableArrayList();
    private final FilteredList<RestaurantModel> filteredList = new FilteredList<>(masterList);

    /**
     * Initializes the restaurant browsing screen.
     * Loads sample restaurants, configures category filtering,
     * and sets up the restaurant list view.
     *
     * @param location  Location used to resolve the root object
     * @param resources Resources used to localize the root object
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        masterList.addAll(
                new RestaurantModel("Pizza Planet", "Fast Food", 4.5),
                new RestaurantModel("Kebab King", "Persian", 4.2),
                new RestaurantModel("Ocean Delight", "Seafood", 4.0),
                new RestaurantModel("Green Garden", "Vegan", 4.3)
        );

        restaurantListView.setItems(filteredList);

        Set<String> categories = new HashSet<>();
        for (RestaurantModel r : masterList) categories.add(r.getCategory());
        categoryComboBox.getItems().add("All");
        categoryComboBox.getItems().addAll(categories);
        categoryComboBox.setValue("All");

        searchField.textProperty().addListener((obs, oldVal, newVal) -> filterList());
        categoryComboBox.setOnAction(e -> filterList());

        restaurantListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                RestaurantModel selected = restaurantListView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    System.out.println("Clicked on: " + selected.getName());
                    // TODO: Open restaurant menu view
                }
            }
        });
    }

    /**
     * Updates the displayed restaurants according to the current
     * search text and selected category.
     */
    private void filterList() {
        String searchText = searchField.getText().toLowerCase().trim();
        String selectedCategory = categoryComboBox.getValue();

        filteredList.setPredicate(r -> {
            boolean matchesSearch = r.getName().toLowerCase().contains(searchText);
            boolean matchesCategory = "All".equals(selectedCategory) || r.getCategory().equals(selectedCategory);
            return matchesSearch && matchesCategory;
        });
    }
}