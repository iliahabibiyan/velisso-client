package model;

import java.util.List;

/**
 * Represents an order placed by a customer.
 * Stores customer information, ordered items, delivery details, and order status.
 *
 * @author Ilia
 */
public class OrderModel {
    private long id;
    private String customerName;
    private String phone;
    private String address;
    private List<OrderItem> items;
    private String status;

    /**
     * Constructs a new OrderModel with the specified order and customer details.
     *
     * @param id           Unique identifier for the order
     * @param customerName Name of the customer
     * @param phone        Customer's phone number
     * @param address      Delivery address
     * @param items        List of items included in the order
     * @param status       Current status of the order
     */
    public OrderModel(long id, String customerName, String phone, String address, List<OrderItem> items, String status) {
        this.id = id;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.items = items;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getStatus() {
        return status;
    }

    /**
     * Updates the current status of the order.
     *
     * @param status The new order status
     */
    public void setStatus(String status) {
        this.status = status;
    }
}