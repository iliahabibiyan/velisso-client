
package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores shared restaurant and menu data for the seller section.
 * Implemented as a singleton so that the same data can be accessed
 * across different controllers.
 *
 * @author Ilia
 */
public class SellerData {
    private static SellerData instance;

    private String restaurantName;
    private String address;
    private String phone;
    private String workHours;
    private String logoPath;

    private final List<MenuItemModel> menuItems = new ArrayList<>();

    private SellerData() {}

    /**
     * Returns the shared SellerData instance.
     *
     * @return The singleton SellerData instance
     */
    public static SellerData getInstance() {
        if (instance == null) instance = new SellerData();
        return instance;
    }

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getWorkHours() { return workHours; }
    public void setWorkHours(String workHours) { this.workHours = workHours; }

    public String getLogoPath() { return logoPath; }
    public void setLogoPath(String logoPath) { this.logoPath = logoPath; }

    public List<MenuItemModel> getMenuItems() { return menuItems; }

    /**
     * Adds a menu item to the restaurant's menu.
     *
     * @param item The menu item to add
     */
    public void addMenuItem(MenuItemModel item) { menuItems.add(item); }
}