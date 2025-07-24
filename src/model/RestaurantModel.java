package model;

/**
 * Represents a restaurant available in the application.
 * Stores basic information such as name, category, and rating.
 *
 * @author Ilia
 */
public class RestaurantModel {
    private String name;
    private String category;
    private double rating;

    /**
     * Constructs a new RestaurantModel with the specified details.
     *
     * @param name     Name of the restaurant
     * @param category Type or category of the restaurant
     * @param rating   Rating assigned to the restaurant
     */
    public RestaurantModel(String name, String category, double rating) {
        this.name = name;
        this.category = category;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return name + " (" + category + ") - ⭐ " + rating;
    }
}