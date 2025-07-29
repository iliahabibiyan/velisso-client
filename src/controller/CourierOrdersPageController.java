package controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.OrderItem;
import model.OrderModel;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for the courier orders page.
 * Displays available orders and allows the courier to update
 * their delivery status.
 *
 * @author Ilia
 */
public class CourierOrdersPageController {

    @FXML
    private TableView<OrderModel> ordersTable;

    @FXML
    private TableColumn<OrderModel, String> customerNameCol;

    @FXML
    private TableColumn<OrderModel, String> addressCol;

    @FXML
    private TableColumn<OrderModel, String> orderDetailsCol;

    @FXML
    private TableColumn<OrderModel, String> statusCol;

    @FXML
    private TableColumn<OrderModel, Void> actionCol;

    /**
     * Initializes the courier orders table, configures its columns,
     * and loads sample orders.
     */
    @FXML
    public void initialize() {
        customerNameCol.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getCustomerName()
                )
        );

        addressCol.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getAddress()
                )
        );

        orderDetailsCol.setCellValueFactory(data -> {
            String details = data.getValue()
                    .getItems()
                    .stream()
                    .map(item -> item.getName() + " x" + item.getQuantity())
                    .collect(Collectors.joining(", "));

            return new SimpleStringProperty(details);
        });

        statusCol.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getStatus()
                )
        );

        addActionButtons();

        List<OrderModel> mockOrders = List.of(
                new OrderModel(
                        1,
                        "Ali Ahmadi",
                        "09123456789",
                        "Tehran, Enghelab St.",
                        List.of(new OrderItem("Pizza", 2)),
                        "submitted"
                ),
                new OrderModel(
                        2,
                        "Sara Zarei",
                        "09351234567",
                        "Karaj, Azadi Blvd.",
                        List.of(
                                new OrderItem("Burger", 1),
                                new OrderItem("Coke", 2)
                        ),
                        "submitted"
                )
        );

        ordersTable.setItems(
                FXCollections.observableArrayList(mockOrders)
        );
    }

    /**
     * Adds action buttons to the order table.
     * The button updates the order status according to its current state.
     */
    private void addActionButtons() {
        actionCol.setCellFactory(param -> new TableCell<>() {
            private final Button actionButton = new Button("Select");

            {
                actionButton.setOnAction(event -> {
                    OrderModel order =
                            getTableView().getItems().get(getIndex());

                    if ("submitted".equals(order.getStatus())) {
                        order.setStatus("on the way");
                        actionButton.setText("Confirm Delivery");

                    } else if ("on the way".equals(order.getStatus())) {
                        order.setStatus("completed");
                        actionButton.setDisable(true);
                    }

                    ordersTable.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    OrderModel order =
                            getTableView().getItems().get(getIndex());

                    if ("completed".equals(order.getStatus())) {
                        actionButton.setDisable(true);
                        actionButton.setText("Done");

                    } else if ("on the way".equals(order.getStatus())) {
                        actionButton.setText("Confirm Delivery");
                        actionButton.setDisable(false);

                    } else {
                        actionButton.setText("Select");
                        actionButton.setDisable(false);
                    }

                    setGraphic(actionButton);
                }
            }
        });
    }
}