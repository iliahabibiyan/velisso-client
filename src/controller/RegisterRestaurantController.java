package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.SellerData;

import java.io.File;
import java.io.IOException;

/**
 * Controller for registering and editing restaurant information.
 * Handles restaurant details, logo selection, and navigation
 * to the menu setup screen.
 *
 * @author Ilia
 */
public class RegisterRestaurantController {

    @FXML
    private TextField restaurantNameField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField workHoursField;

    @FXML
    private ImageView logoImageView;

    @FXML
    private Button uploadLogoBtn;

    @FXML
    private Button saveBtn;

    @FXML
    private Label messageLabel;

    private File selectedLogoFile;

    /**
     * Initializes the restaurant registration screen.
     * Loads previously saved restaurant information and configures
     * the logo upload and save actions.
     */
    @FXML
    private void initialize() {
        SellerData sellerData = SellerData.getInstance();

        if (sellerData.getRestaurantName() != null) {
            restaurantNameField.setText(sellerData.getRestaurantName());
        }

        if (sellerData.getAddress() != null) {
            addressField.setText(sellerData.getAddress());
        }

        if (sellerData.getPhone() != null) {
            phoneField.setText(sellerData.getPhone());
        }

        if (sellerData.getWorkHours() != null) {
            workHoursField.setText(sellerData.getWorkHours());
        }

        if (sellerData.getLogoPath() != null) {
            try {
                Image logo =
                        new Image(
                                new File(sellerData.getLogoPath())
                                        .toURI()
                                        .toString()
                        );

                logoImageView.setImage(logo);
                logoImageView.setFitWidth(100);
                logoImageView.setFitHeight(100);
                logoImageView.setPreserveRatio(true);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        uploadLogoBtn.setOnAction(e -> handleUploadLogo());
        saveBtn.setOnAction(e -> handleSave());
    }

    /**
     * Opens a file chooser and loads a restaurant logo.
     */
    private void handleUploadLogo() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Restaurant Logo");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File file = fileChooser.showOpenDialog(new Stage());

        if (file != null) {
            try {
                Image image = new Image(file.toURI().toString());

                logoImageView.setImage(image);
                logoImageView.setFitWidth(100);
                logoImageView.setFitHeight(100);
                logoImageView.setPreserveRatio(true);

                selectedLogoFile = file;

                messageLabel.setText(
                        "Logo uploaded successfully."
                );
                messageLabel.setStyle(
                        "-fx-text-fill: green;"
                );

            } catch (Exception e) {
                e.printStackTrace();
                messageLabel.setText(
                        "Error loading the image."
                );
                messageLabel.setStyle(
                        "-fx-text-fill: red;"
                );
            }
        }
    }

    /**
     * Prefills restaurant information when returning to the
     * restaurant registration screen from another controller.
     *
     * @param name    Restaurant name
     * @param address Restaurant address
     * @param phone   Restaurant phone number
     */
    public void prefillRestaurant(
            String name,
            String address,
            String phone
    ) {
        restaurantNameField.setText(name);
        addressField.setText(address);
        phoneField.setText(phone);
    }

    /**
     * Validates and saves the restaurant information.
     * After successful validation, opens the menu setup screen.
     */
    private void handleSave() {
        String name = restaurantNameField.getText().trim();
        String address = addressField.getText().trim();
        String phone = phoneField.getText().trim();
        String hours = workHoursField.getText().trim();

        if (name.isEmpty()
                || address.isEmpty()
                || phone.isEmpty()
                || hours.isEmpty()) {

            messageLabel.setText(
                    "Please fill in all fields."
            );
            messageLabel.setStyle(
                    "-fx-text-fill: red;"
            );
            return;
        }

        SellerData sellerData = SellerData.getInstance();

        sellerData.setRestaurantName(name);
        sellerData.setAddress(address);
        sellerData.setPhone(phone);
        sellerData.setWorkHours(hours);

        if (selectedLogoFile != null) {
            sellerData.setLogoPath(
                    selectedLogoFile.getAbsolutePath()
            );
        }

        messageLabel.setText(
                "Restaurant registered successfully."
        );
        messageLabel.setStyle(
                "-fx-text-fill: green;"
        );

        goToMenuSetup();
    }

    /**
     * Opens the menu setup screen.
     */
    @FXML
    private void goToMenuSetup() {
        try {
            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource("/menuSetup.fxml")
                    );

            Parent menuRoot = loader.load();

            Stage stage =
                    (Stage) restaurantNameField
                            .getScene()
                            .getWindow();

            Scene scene = new Scene(menuRoot);
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}