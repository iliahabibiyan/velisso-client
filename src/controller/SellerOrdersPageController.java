package controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import model.OrderItem;
import model.OrderModel;
import java.util.*;
import javafx.beans.property.SimpleStringProperty;
import java.util.stream.Collectors;

/**
 * Controller for the seller orders page.
 * Displays customer orders and allows the seller to update
 * their current status.
 *
 * @author Ilia
 */
public class SellerOrdersPageController {

    @FXML
    private TableView<OrderModel> ordersTable;
    @FXML
    private TableColumn<OrderModel, String> customerNameCol;
    @FXML
    private TableColumn<OrderModel, String> phoneNumberCol;
    @FXML
    private TableColumn<OrderModel, String> addressCol;
    @FXML
    private TableColumn<OrderModel, String> orderDetailsCol;
    @FXML
    private TableColumn<OrderModel, String> statusCol;

    /**
     * Initializes the orders table, configures order information
     * columns, and enables status editing.
     */
    @FXML
    public void initialize() {

        ordersTable.setEditable(true);

        var statuses = FXCollections.observableArrayList(
                "submitted",
                "finding courier",
                "on the way",
                "completed",
                "cancelled",
                "waiting vendor",
                "unpaid and cancelled"
        );

        statusCol.setCellFactory(ComboBoxTableCell.forTableColumn(statuses));

        statusCol.setOnEditCommit(event -> {
            OrderModel order = event.getRowValue();
            String newStatus = event.getNewValue();
            order.setStatus(newStatus);
            ordersTable.refresh();
        });

        customerNameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomerName()));
        phoneNumberCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhone()));
        addressCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAddress()));
        orderDetailsCol.setCellValueFactory(data -> {
            String details = data.getValue().getItems().stream()
                    .map(item -> item.getName() + " x" + item.getQuantity())
                    .collect(Collectors.joining(", "));
            return new SimpleStringProperty(details);
        });

        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));

        List<OrderModel> mockOrders = List.of(
                new OrderModel(1, "Ali Ahmadi", "09123456789", "Tehran, Enghelab St.",
                        List.of(new OrderItem("Pizza", 2), new OrderItem("Fries", 1)), "submitted"),
                new OrderModel(2, "Sara Zarei", "09351234567", "Karaj, Azadi Blvd.",
                        List.of(new OrderItem("Burger", 1), new OrderItem("Coke", 2)), "submitted")
        );

        ordersTable.getItems().setAll(mockOrders);
    }
}
