package model;


/**
 * Represents an item within a shopping cart.
 * Stores details such as item identity, quantity, and pricing.
 *
 * @author Ilia
 */
public class CartItemModel {
    private int itemId;
    private String itemName;
    private int quantity;
    private double price;

    /**
     * Constructs a new CartItemModel with the specified details.
     *
     * @param itemId   Unique identifier for the item
     * @param itemName Name of the menu item
     * @param quantity Number of units added to the cart
     * @param price    Price per unit
     */
    public CartItemModel(int itemId, String itemName, int quantity, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    /**
     * Updates the quantity of the item in the cart.
     *
     * @param quantity The new quantity to set
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }

    /**
     * Calculates the total price for this cart item based on quantity.
     *
     * @return The total cost (quantity * price)
     */
    public double getTotalPrice() { return quantity * price; }
}