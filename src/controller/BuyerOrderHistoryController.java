package controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import model.OrderItem;
import model.OrderModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for displaying and filtering the buyer's order history.
 * Allows users to review completed orders and inspect order information.
 *
 * @author Ilia
 */
public class BuyerOrderHistoryController {

    @FXML
    private TableView<OrderModel> orderTable;

    @FXML
    private TableColumn<OrderModel, String> idCol;

    @FXML
    private TableColumn<OrderModel, String> addressCol;

    @FXML
    private TableColumn<OrderModel, String> itemsCol;

    @FXML
    private TableColumn<OrderModel, String> statusCol;

    @FXML
    private TableColumn<OrderModel, Void> reviewCol;

    @FXML
    private TextField statusFilter;

    @FXML
    private TextField dateFilter;

    private final ObservableList<OrderModel> allOrders =
            FXCollections.observableArrayList();

    /**
     * Initializes the order history table and loads sample orders.
     * Configures table columns and review actions.
     */
    @FXML
    public void initialize() {
        idCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        String.valueOf(data.getValue().getId())
                )
        );

        addressCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getAddress()
                )
        );

        itemsCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue()
                                .getItems()
                                .stream()
                                .map(OrderItem::getName)
                                .collect(Collectors.joining(", "))
                )
        );

        statusCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getStatus()
                )
        );

        addReviewButtonToTable();

        allOrders.addAll(generateMockOrders());
        orderTable.setItems(allOrders);
    }

    /**
     * Filters the order history using the entered status and date values.
     */
    @FXML
    public void onFilterClicked() {
        String statusText = statusFilter.getText().toLowerCase().trim();
        String dateText = dateFilter.getText().trim();

        List<OrderModel> filtered = allOrders.stream()
                .filter(order -> {
                    boolean matchesStatus =
                            statusText.isEmpty()
                                    || order.getStatus()
                                    .toLowerCase()
                                    .contains(statusText);

                    boolean matchesDate =
                            dateText.isEmpty()
                                    || String.valueOf(order.getId())
                                    .startsWith(dateText.replace("-", ""));

                    return matchesStatus && matchesDate;
                })
                .collect(Collectors.toList());

        orderTable.setItems(
                FXCollections.observableArrayList(filtered)
        );
    }

    /**
     * Adds a review button to each order row.
     * Reviews are only available for completed orders.
     */
    private void addReviewButtonToTable() {
        reviewCol.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Give Review");

            {
                btn.setOnAction(event -> {
                    OrderModel order =
                            getTableView().getItems().get(getIndex());

                    if ("completed".equalsIgnoreCase(order.getStatus())) {
                        openReviewDialog(order);
                    } else {
                        Alert alert =
                                new Alert(Alert.AlertType.INFORMATION);

                        alert.setTitle("Not Allowed");
                        alert.setHeaderText(null);
                        alert.setContentText(
                                "You can only review completed orders."
                        );
                        alert.showAndWait();
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });
    }

    /**
     * Opens a dialog that allows the user to rate an order
     * and enter a review comment.
     *
     * @param order The order being reviewed
     */
    private void openReviewDialog(OrderModel order) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Submit Review");

        Label ratingLabel = new Label("Rating (1 to 5):");

        ComboBox<Integer> ratingBox = new ComboBox<>();
        ratingBox.getItems().addAll(1, 2, 3, 4, 5);
        ratingBox.setValue(5);

        Label commentLabel = new Label("Your comment:");

        TextArea commentArea = new TextArea();
        commentArea.setPrefRowCount(4);

        ButtonType submitButtonType =
                new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(submitButtonType, ButtonType.CANCEL);

        dialog.getDialogPane().setContent(
                new VBox(
                        10,
                        ratingLabel,
                        ratingBox,
                        commentLabel,
                        commentArea
                )
        );

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                int rating = ratingBox.getValue();
                String comment = commentArea.getText();

                System.out.println("Order ID: " + order.getId());
                System.out.println("Rating: " + rating);
                System.out.println("Comment: " + comment);
            }

            return null;
        });

        dialog.showAndWait();
    }

    /**
     * Creates sample orders for populating the order history screen.
     *
     * @return List of sample orders
     */
    private List<OrderModel> generateMockOrders() {
        List<OrderModel> list = new ArrayList<>();

        list.add(
                new OrderModel(
                        20250725,
                        "Ali",
                        "09120000001",
                        "Tehran , Keshavarz Blv",
                        List.of(
                                new OrderItem("Pizza", 1),
                                new OrderItem("Drink", 2)
                        ),
                        "finding courier"
                )
        );

        list.add(
                new OrderModel(
                        20250726,
                        "Sara",
                        "09120000002",
                        "Tehran , Valiasr Sqr  ",
                        List.of(
                                new OrderItem("burger", 1)
                        ),
                        "completed"
                )
        );

        list.add(
                new OrderModel(
                        20250727,
                        "Mehdi",
                        "09120000003",
                        "Tehran , Tajrish  ",
                        List.of(
                                new OrderItem("Hot Dog", 2)
                        ),
                        "waiting vendors"
                )
        );

        return list;
    }
}