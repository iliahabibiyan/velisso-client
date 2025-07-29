package controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller for the payment screen.
 * Displays order payment information and simulates
 * the payment process for the frontend prototype.
 *
 * @author Ilia
 */
public class PaymentController {

    @FXML
    private Label orderIdLabel;

    @FXML
    private Label amountLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private TextField cardNumberField;

    private long orderId;
    private double amount;

    /**
     * Sets the order information displayed on the payment screen.
     *
     * @param orderId Unique identifier of the order
     * @param amount  Total payment amount
     */
    public void setPaymentData(long orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;

        orderIdLabel.setText("Order's id: #" + orderId);
        amountLabel.setText(
                String.format("amount: %.2f dollar", amount)
        );
    }

    /**
     * Validates the entered card number and simulates
     * a payment operation.
     */
    @FXML
    private void onPayClicked() {
        String cardNumber = cardNumberField.getText().trim();

        if (cardNumber.isEmpty() || cardNumber.length() < 12) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("❌ Enter a valid card number");
            return;
        }

        messageLabel.setText("processing payment");

        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }

            Platform.runLater(() -> {
                messageLabel.setStyle(
                        "-fx-text-fill: lightgreen;"
                );
                messageLabel.setText("✅Payment successful");
            });
        }).start();
    }
}