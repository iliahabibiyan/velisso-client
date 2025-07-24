package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import model.MenuItemModel;
import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

/**
 * Controller for browsing available food items.
 * Provides search and category filtering, displays food items,
 * and allows users to add items to the shopping cart.
 *
 * @author Ilia
 */
public class BrowseFoodsController implements Initializable {

    @FXML private TextField searchField;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private ListView<MenuItemModel> foodsListView;
    @FXML private Button viewCartBtn;

    private final ObservableList<MenuItemModel> masterList = FXCollections.observableArrayList();
    private final FilteredList<MenuItemModel> filteredList = new FilteredList<>(masterList, p -> true);

    /**
     * Initializes the food browsing screen.
     * Loads sample food items, configures category filtering,
     * search functionality, list cell appearance, and cart navigation.
     *
     * @param location  Location used to resolve the root object
     * @param resources Resources used to localize the root object
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        masterList.addAll(
                new MenuItemModel("Cheeseburger", 5.99, "Burger", "Tasty cheeseburger", 50,
                        new javafx.scene.image.Image(getClass().getResourceAsStream("/images/food.png"))),
                new MenuItemModel("Margherita Pizza", 8.49, "Pizza", "Classic pizza", 30,
                        new javafx.scene.image.Image(getClass().getResourceAsStream("/images/restaurant.png"))),
                new MenuItemModel("French Fries", 2.99, "Snack", "Crispy fries", 100,
                        new javafx.scene.image.Image(getClass().getResourceAsStream("/images/food.png")))
        );

        foodsListView.setItems(filteredList);

        Set<String> cats = new HashSet<>();
        masterList.forEach(item -> cats.add(item.getCategory()));
        categoryComboBox.getItems().add("All");
        categoryComboBox.getItems().addAll(cats);
        categoryComboBox.setValue("All");

        searchField.textProperty().addListener((obs, o, n) -> updateFilter());
        categoryComboBox.setOnAction(e -> updateFilter());

        foodsListView.setCellFactory(lv -> new ListCell<>() {
            private final ImageView iv = new ImageView();
            private final Label nameLabel = new Label();
            private final Label priceLabel = new Label();
            private final Button addBtn = new Button("Add to Cart");
            private final VBox vbox = new VBox(nameLabel, priceLabel, addBtn);
            private final HBox hbox = new HBox(iv, vbox);

            {
                hbox.setSpacing(10);
                vbox.setSpacing(5);
                nameLabel.setStyle("-fx-text-fill: black; -fx-font-size: 14px;");
                priceLabel.setStyle("-fx-text-fill: #ccc;");
                addBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
                iv.setFitWidth(50);
                iv.setFitHeight(50);
            }

            @Override
            protected void updateItem(MenuItemModel item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    iv.setImage(item.getImage());
                    nameLabel.setText(item.getName());
                    priceLabel.setText(String.format("$%.2f", item.getPrice()));
                    addBtn.setOnAction(e -> {
                        CartController.getInstance()
                                .addItem(itemHash(item), item.getName(), item.getPrice());
                    });
                    setGraphic(hbox);
                }
            }
            private int itemHash(MenuItemModel item) {
                return item.getName().hashCode();
            }
        });

        viewCartBtn.setOnAction(e -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/cart.fxml"));
                Parent root = loader.load();
                Stage stage = (Stage) viewCartBtn.getScene().getWindow();
                stage.setScene(new Scene(root));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    /**
     * Updates the displayed food items according to the current
     * search text and selected category.
     */
    private void updateFilter() {
        String txt = searchField.getText().toLowerCase().trim();
        String cat = categoryComboBox.getValue();
        filteredList.setPredicate(item -> {
            boolean matchName = item.getName().toLowerCase().contains(txt);
            boolean matchCat  = "All".equals(cat) || item.getCategory().equals(cat);
            return matchName && matchCat;
        });
    }
}