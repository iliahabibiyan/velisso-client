package model;

/**
 * Represents a single item within a finalized order.
 * This is a lightweight model focused on the name and quantity ordered.
 *
 * @author Ilia
 */
public class OrderItem {
    private String name;
    private int quantity;

    /**
     * Constructs an OrderItem.
     *
     * @param name     The name of the ordered item
     * @param quantity The number of units purchased
     */
    public OrderItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
}