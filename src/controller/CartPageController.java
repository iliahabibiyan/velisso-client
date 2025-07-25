package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import model.CartItemModel;

/**
 * Controller for the shopping cart page.
 * Displays cart items, handles item quantity changes and removal,
 * and provides navigation to the payment page.
 *
 * @author Ilia
 */
public class CartPageController {

    @FXML
    private TableView<CartItemModel> cartTable;

    @FXML
    private TableColumn<CartItemModel, String> nameColumn;

    @FXML
    private TableColumn<CartItemModel, Integer> quantityColumn;

    @FXML
    private TableColumn<CartItemModel, Double> priceColumn;

    @FXML
    private TableColumn<CartItemModel, Double> totalPriceColumn;

    @FXML
    private Label totalLabel;

    @FXML
    private Button clearCartButton;

    @FXML
    private Button removeItemButton;

    @FXML
    private Button submitOrderButton;

    /**
     * Initializes the cart page and configures table columns,
     * cart actions, and order submission behavior.
     */
    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("itemName")
        );

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity")
        );

        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>("price")
        );

        totalPriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalPrice")
        );

        refreshTable();

        removeItemButton.setOnAction(e -> {
            CartItemModel selected =
                    cartTable.getSelectionModel().getSelectedItem();

            if (selected != null) {
                CartController.getInstance()
                        .removeItem(selected.getItemId());

                refreshTable();
            }
        });

        clearCartButton.setOnAction(e -> {
            CartController.getInstance().clearCart();
            refreshTable();
        });

        cartTable.setRowFactory(tv -> {
            TableRow<CartItemModel> row = new TableRow<>();

            row.setOnMouseClicked(evt -> {
                if (!row.isEmpty()) {
                    CartItemModel item = row.getItem();

                    if (evt.getButton() == MouseButton.PRIMARY
                            && evt.getClickCount() == 2) {

                        item.setQuantity(item.getQuantity() + 1);
                        refreshTable();

                    } else if (evt.getButton() == MouseButton.SECONDARY
                            && evt.getClickCount() == 1) {

                        int quantity = item.getQuantity() - 1;

                        if (quantity <= 0) {
                            CartController.getInstance()
                                    .removeItem(item.getItemId());
                        } else {
                            item.setQuantity(quantity);
                        }

                        refreshTable();
                    }
                }
            });

            return row;
        });

        submitOrderButton.setOnAction(e -> {
            if (CartController.getInstance().isEmpty()) {
                showAlert("Your cart is empty!");
            } else {
                System.out.println("✔ Order submitted!");
                openPaymentPage();
            }
        });
    }

    /**
     * Refreshes the cart table and updates the displayed total price.
     */
    private void refreshTable() {
        cartTable.getItems().setAll(
                CartController.getInstance().getCartItems()
        );

        totalLabel.setText(
                String.format(
                        "$%.2f",
                        CartController.getInstance().getTotalCartPrice()
                )
        );
    }

    /**
     * Displays an informational alert to the user.
     *
     * @param msg Message to display
     */
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    /**
     * Opens the payment page and passes the current order information
     * to the payment controller.
     */
    private void openPaymentPage() {
        try {
            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource("/PaymentView.fxml")
                    );

            Parent root = loader.load();

            PaymentController paymentController =
                    loader.getController();

            long orderId = 123456;
            double amount =
                    CartController.getInstance().getTotalCartPrice();

            paymentController.setPaymentData(orderId, amount);

            Stage stage =
                    (Stage) submitOrderButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Order's Payment");

        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("error in opening payment page");
        }
    }
}