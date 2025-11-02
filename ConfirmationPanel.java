import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * ConfirmationPanel.java
 * Shows final friendly confirmation with transaction id and details.
 * (NOW STYLED WITH THEME)
 */
public class ConfirmationPanel extends JPanel {
    PaymentGatewayMain app;
    JTextArea summary;

    public ConfirmationPanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(10, 20));
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel title = new JLabel("✅ Order Confirmed!", SwingConstants.CENTER);
        // THEME: Use a large header font and our "success" green color
        title.setFont(Theme.FONT_HEADER);
        title.setForeground(Theme.COLOR_SUCCESS);
        add(title, BorderLayout.NORTH);

        // --- 2. Summary Text Area ---
        summary = new JTextArea();
        summary.setEditable(false);
        // THEME: Use the theme background and body styles
        summary.setBackground(Theme.COLOR_BACKGROUND);
        summary.setFont(Theme.FONT_BODY);
        summary.setForeground(Theme.COLOR_TEXT_PRIMARY);
        // THEME: Make the border invisible so it blends in
        summary.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(summary, BorderLayout.CENTER);

        // --- 3. Bottom Button Panel ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        // THEME: Match background
        bottom.setBackground(Theme.COLOR_BACKGROUND);
        
        JButton done = new JButton("Finish");
        // THEME: Style as a primary action button
        done.setFont(Theme.FONT_BUTTON);
        done.setBackground(Theme.COLOR_PRIMARY);
        done.setForeground(Theme.COLOR_PRIMARY_TEXT);
        done.setOpaque(true);
        done.setBorderPainted(false);
        
        done.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Thanks for ordering with FoodiePay! Enjoy your meal 😊");
            System.exit(0); // Quits the application
        });
        
        bottom.add(done);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Called by PaymentGatewayMain before showing this panel.
     * This ensures all text is up-to-date.
     */
    public void updateConfirmation() {
        PaymentState st = app.getState();
        
        // This logic was good! It ensures we have a transaction ID.
        // We just need to use the getter.
        if (st.getTransactionId() == null || st.getTransactionId().isEmpty()) {
             // This method needs to be added to PaymentState!
             // See the updated PaymentState.java class below.
            st.generateTransactionId();
        }

        // Use getters from the PaymentState for clean data access
        StringBuilder sb = new StringBuilder();
        sb.append(st.getPaymentMethod()).append("\n\n");
        sb.append("Status: ").append(st.getPaymentStatus()).append("\n");
        sb.append("Transaction ID: ").append(st.getTransactionId()).append("\n");
        sb.append("Amount: ₹").append(new DecimalFormat("#.00").format(st.getOrderAmount())).append("\n\n");
        sb.append("Your food is being prepared 👨‍🍳\n");
        sb.append("Estimated delivery: 30 minutes 🚗💨\n\n");
        sb.append("If you have questions, contact support@foodiepay.example");

        summary.setText(sb.toString());
    }
}