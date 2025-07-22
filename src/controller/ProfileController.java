package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

/**
 * Controller for the user profile screen.
 * Configures the profile form according to the user's role,
 * handles profile image selection, and navigates to the appropriate
 * next screen after saving the profile.
 *
 * @author Ilia
 */
public class ProfileController {

    private String userRole;

    @FXML
    private TextField addressField;

    @FXML
    private Label addressLabel;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField bankNameField;

    @FXML
    private TextField accountNumberField;

    @FXML
    private TextField brandNameField;

    @FXML
    private TextArea brandDescriptionField;

    @FXML
    private Button uploadImageBtn;

    @FXML
    private Button saveBtn;

    @FXML
    private Label errorLabel;

    @FXML
    private ImageView profileImageView;

    @FXML
    private TextField fullNameField;

    @FXML
    private Label bankLabel;

    @FXML
    private Label brandLabel;

    /**
     * Sets the user's role and configures the profile form accordingly.
     *
     * @param role The user's role
     */
    public void setUserRole(String role) {
        this.userRole = role;
        configureUIBasedOnRole();
    }

    /**
     * Sets the initial phone number displayed in the profile form.
     *
     * @param phone Initial phone number
     */
    public void setInitialPhone(String phone) {
        phoneField.setText(phone);
    }

    /**
     * Sets the initial address displayed in the profile form.
     *
     * @param address Initial address
     */
    public void setInitialAddress(String address) {
        if (addressField.isVisible()) {
            addressField.setText(address);
        }
    }

    /**
     * Sets the user's full name in the profile form.
     *
     * @param fullName User's full name
     */
    public void setFullName(String fullName) {
        fullNameField.setText(fullName);
    }

    /**
     * Configures the visibility of profile fields based on the user's role.
     */
    private void configureUIBasedOnRole() {
        if (userRole == null) {
            return;
        }

        boolean isSeller = userRole.equalsIgnoreCase("Seller");
        boolean isCourier = userRole.equalsIgnoreCase("Courier");

        bankNameField.setVisible(isSeller || isCourier);
        accountNumberField.setVisible(isSeller || isCourier);
        bankLabel.setVisible(isSeller || isCourier);

        brandNameField.setVisible(isSeller);
        brandDescriptionField.setVisible(isSeller);
        brandLabel.setVisible(isSeller);

        addressField.setVisible(!userRole.equalsIgnoreCase("Courier"));
        addressLabel.setVisible(!userRole.equalsIgnoreCase("Courier"));
    }

    /**
     * Opens a file chooser and loads the selected profile image.
     */
    @FXML
    private void handleUploadImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Profile Image");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Images",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File selectedFile = fileChooser.showOpenDialog(new Stage());

        if (selectedFile != null) {
            try {
                Image image = new Image(selectedFile.toURI().toString());

                profileImageView.setImage(image);
                profileImageView.setFitWidth(100);
                profileImageView.setFitHeight(100);
                profileImageView.setPreserveRatio(true);

                System.out.println("Image has been uploaded");
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error: Could not load image");
            }
        }
    }

    /**
     * Initializes the profile screen and configures the image upload action.
     */
    @FXML
    private void initialize() {
        uploadImageBtn.setOnAction(e -> handleUploadImage());
    }

    /**
     * Saves the profile information and opens the next screen
     * according to the user's role.
     */
    @FXML
    private void handleSave() {
        errorLabel.setText("اطلاعات ذخیره شد.");
        errorLabel.setStyle("-fx-text-fill: green;");

        try {
            FXMLLoader loader;

            if ("Seller".equalsIgnoreCase(userRole)) {
                loader = new FXMLLoader(
                        getClass().getResource("/registerRestaurant.fxml")
                );

                Parent root = loader.load();

                RegisterRestaurantController controller =
                        loader.getController();

                controller.prefillRestaurant(
                        brandNameField.getText(),
                        addressField.getText(),
                        phoneField.getText()
                );

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Register Your Restaurant");
                stage.show();

            } else if ("Buyer".equalsIgnoreCase(userRole)) {
                loader = new FXMLLoader(
                        getClass().getResource("/BuyerDashboard.fxml")
                );

                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Buyer Dashboard");
                stage.show();

            } else if ("Courier".equalsIgnoreCase(userRole)) {
                loader = new FXMLLoader(
                        getClass().getResource("/CourierOrdersPage.fxml")
                );

                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Courier Dashboard");
                stage.show();
            }

            ((Stage) saveBtn.getScene().getWindow()).close();

        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("خطا در باز کردن صفحه بعدی");
            errorLabel.setStyle("-fx-text-fill: red;");
        }
    }
}