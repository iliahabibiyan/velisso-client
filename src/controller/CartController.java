package controller;

import model.CartItemModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the user's shopping cart.
 * Implemented as a singleton so that cart data can be shared
 * across different controllers.
 *
 * @author Ilia
 */
public class CartController {

    private static CartController instance;
    private final List<CartItemModel> cartItems;

    private CartController() {
        cartItems = new ArrayList<>();
    }

    /**
     * Returns the shared CartController instance.
     *
     * @return The singleton CartController instance
     */
    public static CartController getInstance() {
        if (instance == null) {
            instance = new CartController();
        }
        return instance;
    }

    /**
     * Adds an item to the cart.
     * If the item already exists, its quantity is increased.
     *
     * @param itemId   Unique identifier for the item
     * @param itemName Name of the item
     * @param price    Price per unit
     */
    public void addItem(int itemId, String itemName, double price) {
        for (CartItemModel item : cartItems) {
            if (item.getItemId() == itemId) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }

        cartItems.add(new CartItemModel(itemId, itemName, 1, price));
    }

    /**
     * Removes an item from the cart using its ID.
     *
     * @param itemId ID of the item to remove
     */
    public void removeItem(int itemId) {
        cartItems.removeIf(item -> item.getItemId() == itemId);
    }

    /**
     * Removes all items from the cart.
     */
    public void clearCart() {
        cartItems.clear();
    }

    /**
     * Returns the current items in the cart.
     *
     * @return List of cart items
     */
    public List<CartItemModel> getCartItems() {
        return cartItems;
    }

    /**
     * Calculates the total price of all items in the cart.
     *
     * @return Total cart price
     */
    public double getTotalCartPrice() {
        return cartItems.stream()
                .mapToDouble(CartItemModel::getTotalPrice)
                .sum();
    }

    /**
     * Checks whether the cart contains no items.
     *
     * @return {@code true} if the cart is empty, otherwise {@code false}
     */
    public boolean isEmpty() {
        return cartItems.isEmpty();
    }
}