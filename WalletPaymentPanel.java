import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.Map; // Import Map

/**
 * WalletPaymentPanel.java
 * Shows available wallets and balances; pays if enough balance.
 * (NOW STYLED WITH THEME & improved logic)
 */
public class WalletPaymentPanel extends JPanel {
    PaymentGatewayMain app;

    public WalletPaymentPanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(10, 20)); // More vertical gap
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel title = new JLabel("Wallet Payment", SwingConstants.CENTER);
        // THEME: Apply subheader font and text color
        title.setFont(Theme.FONT_SUBHEADER);
        title.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // --- 2. Center List of Wallets ---
        // GridLayout(0, 1) is a good way to stack items vertically
        JPanel center = new JPanel(new GridLayout(0, 1, 8, 8));
        center.setBackground(Theme.COLOR_BACKGROUND);
        
        // **FIX: Use getters from PaymentState**
        PaymentState st = app.getState();
        double orderAmount = st.getOrderAmount();
        Map<String, Double> wallets = st.getWalletBalances();

        // Loop through each wallet in the map
        for (String wallet : wallets.keySet()) {
            double balance = wallets.get(wallet);

            // Create a row panel for this wallet
            JPanel row = new JPanel(new BorderLayout(8, 8));
            row.setBackground(Theme.COLOR_BACKGROUND);

            // 1. Create the label
            String labelText = String.format("%s (Balance: ₹%.2f)", wallet, balance);
            JLabel walletLabel = new JLabel(labelText);
            walletLabel.setFont(Theme.FONT_BODY);

            // 2. Create the button
            JButton payBtn = new JButton("Pay with " + wallet);
            payBtn.setFont(Theme.FONT_BUTTON);

            // 3. Style button/label based on balance
            if (balance >= orderAmount) {
                // SUFFICIENT FUNDS: Style as a primary button
                walletLabel.setForeground(Theme.COLOR_TEXT_PRIMARY);
                payBtn.setBackground(Theme.COLOR_PRIMARY);
                payBtn.setForeground(Theme.COLOR_PRIMARY_TEXT);
                payBtn.setOpaque(true);
                payBtn.setBorderPainted(false);
                
                // Add click listener to process payment
                payBtn.addActionListener(e -> {
                    // Update the balance in the state's map
                    wallets.put(wallet, balance - orderAmount); 
                    
                    // **FIX: Set payment method details for confirmation**
                    String msg = "Paid ₹" + new DecimalFormat("#.00").format(orderAmount) + " using " + wallet + ".";
                    st.setPaymentMethod(msg);
                    
                    app.show("Processing");
                });

            } else {
                // INSUFFICIENT FUNDS: Style as disabled
                // **UX Improvement:** Show text in red
                walletLabel.setForeground(Theme.COLOR_ERROR); 
                // **UX Improvement:** Disable the button
                payBtn.setEnabled(false); 
            }

            row.add(walletLabel, BorderLayout.CENTER);
            row.add(payBtn, BorderLayout.EAST);
            center.add(row);
        }

        add(center, BorderLayout.CENTER);

        // --- 3. Bottom Panel (for Back button) ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.COLOR_BACKGROUND);
        JButton back = new JButton("Back");
        // THEME: Style as a secondary/flat button
        back.setFont(Theme.FONT_BUTTON);
        back.setForeground(Theme.COLOR_PRIMARY);
        back.setOpaque(false);
        back.setContentAreaFilled(false);
        back.setBorderPainted(false);
        back.addActionListener(e -> app.show("Choice")); // This is correct
        
        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);
    }
}