import java.util.HashMap;
import java.util.Map;
import java.util.UUID; // A better way to get unique IDs

/**
 * PaymentState.java
 * Holds all shared data for the application.
 * (Correct, up-to-date version with getters/setters and wallets)
 */
public class PaymentState {

    // --- Private Fields ---
    // Data is kept private to protect it from being
    // changed by accident by other classes.
    private double orderAmount;
    private String paymentMethod;
    private String paymentStatus;
    private String transactionId;
    private Map<String, Double> walletBalances;

    // --- Constructor ---
    public PaymentState() {
        this.orderAmount = 750.00; // Using the amount from your file
        this.paymentStatus = "PENDING"; // Default status

        // Initialize wallet balances
        walletBalances = new HashMap<>();
        walletBalances.put("Paytm Wallet", 1200.0);
        walletBalances.put("Amazon Pay", 300.0);
        walletBalances.put("PhonePe Wallet", 50.0);
    }

    /**
     * Generates a unique transaction ID.
     */
    public void generateTransactionId() {
        // This creates a more unique ID than the Random class
        this.transactionId = "FP-" + UUID.randomUUID().toString().substring(0, 13).toUpperCase();
    }

    // --- Public Getters and Setters ---
    // Other classes MUST use these public methods to get or set the private data.

    public double getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(double orderAmount) {
        this.orderAmount = orderAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    /**
     * A getter for the wallet balances map, so other panels
     * (like WalletPaymentPanel) can read them.
     */
    public Map<String, Double> getWalletBalances() {
        return walletBalances;
    }
}