package model;

import javafx.beans.property.*;
import javafx.scene.image.Image;


/**
 * Data model for a menu item in the restaurant's inventory.
 * Utilizes JavaFX properties for seamless UI data binding.
 *
 * @author Ilia
 */
public class MenuItemModel {
    private final StringProperty name;
    private final DoubleProperty price;
    private final StringProperty category;
    private final StringProperty description;
    private final IntegerProperty stock;
    private transient Image image;
    private final StringProperty imagePath;

    /**
     * Initializes a menu item with its core attributes and image.
     *
     * @param name        Name of the food or drink
     * @param price       Cost of the item
     * @param category    Food category (e.g., Fast Food, Dessert)
     * @param description Short description of the item
     * @param stock       Available quantity in inventory
     * @param image       The Image object for UI display
     */
    public MenuItemModel(String name, double price, String category, String description, int stock, Image image) {
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleDoubleProperty(price);
        this.category = new SimpleStringProperty(category);
        this.description = new SimpleStringProperty(description);
        this.stock = new SimpleIntegerProperty(stock);
        this.imagePath = new SimpleStringProperty("");
        this.image = image;
    }

    public StringProperty nameProperty() { return name; }
    public DoubleProperty priceProperty() { return price; }
    public StringProperty categoryProperty() { return category; }

    public String getDescription() { return description.get(); }
    public void setDescription(String desc) { description.set(desc); }
    public StringProperty descriptionProperty() { return description; }

    public int getStock() { return stock.get(); }
    public void setStock(int s) { stock.set(s); }
    public IntegerProperty stockProperty() { return stock; }

    public Image getImage() { return image; }
    public void setImage(Image img) { this.image = img; }

    public String getName() {
        return name.get();
    }
    public double getPrice() {
        return price.get();
    }
    public String getCategory(){
        return category.get();
    }
    public String getImagePath(){
        return imagePath.get();
    }
    public void setImagePath(String path) {
        this.imagePath.set(path);
        this.image = new Image("file:" + path);
    }
    public StringProperty imagePathProperty() {
        return imagePath;
    }
}