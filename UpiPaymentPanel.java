import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * UpiPaymentPanel.java
 * Lets user pick a UPI app button or enter a manual UPI ID.
 * (NOW STYLED WITH THEME & improved layout)
 */
public class UpiPaymentPanel extends JPanel {
    PaymentGatewayMain app;
    JTextField upiField; // Store as class member

    public UpiPaymentPanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(10, 20)); // More vertical gap
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel title = new JLabel("UPI Payment", SwingConstants.CENTER);
        // THEME: Apply subheader font and text color
        title.setFont(Theme.FONT_SUBHEADER);
        title.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // --- 2. Center Content Panel ---
        // We use BoxLayout to stack components vertically
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(Theme.COLOR_BACKGROUND);
        
        // -- "Choose an app" Label --
        JLabel chooseLabel = new JLabel("Choose an app:");
        chooseLabel.setFont(Theme.FONT_LABEL);
        chooseLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        chooseLabel.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left
        center.add(chooseLabel);
        
        // Add a small 5px vertical spacer
        center.add(Box.createRigidArea(new Dimension(0, 5)));

        // -- App Buttons Panel --
        JPanel appsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        appsPanel.setBackground(Theme.COLOR_BACKGROUND);
        appsPanel.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left
        
        String[] apps = {"Google Pay", "PhonePe", "Paytm", "BHIM"};
        for (String appName : apps) {
            JButton b = new JButton(appName);
            // THEME: Style as "tag" or "chip" buttons
            b.setFont(Theme.FONT_BODY);
            b.setBackground(Theme.COLOR_CARD_BACKGROUND); // White
            b.setForeground(Theme.COLOR_TEXT_PRIMARY); // Black text
            b.setBorder(BorderFactory.createLineBorder(Theme.COLOR_BORDER)); // Light border
            
            b.addActionListener(e -> {
                // **FIX: Use PaymentState setters/getters**
                double amount = app.getState().getOrderAmount();
                String msg = "Paid ₹" + new DecimalFormat("#.00").format(amount) + " via " + appName;
                app.getState().setPaymentMethod(msg);
                app.show("Processing");
            });
            appsPanel.add(b);
        }
        center.add(appsPanel);

        // Add a 20px vertical spacer
        center.add(Box.createRigidArea(new Dimension(0, 20)));

        // -- UPI ID Panel --
        // Use BorderLayout to stack label, field, and button
        JPanel idPanel = new JPanel(new BorderLayout(8, 8));
        idPanel.setBackground(Theme.COLOR_BACKGROUND);
        idPanel.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left

        JLabel idLabel = new JLabel("Or enter UPI ID (like name@bank):");
        idLabel.setFont(Theme.FONT_LABEL);
        idLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        idPanel.add(idLabel, BorderLayout.NORTH);

        upiField = new JTextField();
        upiField.setFont(Theme.FONT_BODY);
        upiField.setBorder(Theme.BORDER_FIELD);
        idPanel.add(upiField, BorderLayout.CENTER);

        JButton payById = new JButton("Pay with UPI ID");
        // THEME: Style as a primary action button
        payById.setFont(Theme.FONT_BUTTON);
        payById.setBackground(Theme.COLOR_PRIMARY);
        payById.setForeground(Theme.COLOR_PRIMARY_TEXT);
        payById.setOpaque(true);
        payById.setBorderPainted(false);
        payById.addActionListener(e -> onPayById()); // Call helper method
        idPanel.add(payById, BorderLayout.SOUTH);

        center.add(idPanel);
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

    /**
     * Helper method called when "Pay with UPI ID" is clicked.
     */
    private void onPayById() {
        String upi = upiField.getText().trim();
        
        // Validation logic (this was already good!)
        if (upi.isEmpty() || !upi.contains("@")) {
            JOptionPane.showMessageDialog(this, "Enter a valid UPI ID (example: rahul@okaxis).", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // **FIX: Use PaymentState setters/getters**
        double amount = app.getState().getOrderAmount();
        String msg = "Paid ₹" + new DecimalFormat("#.00").format(amount) + " using UPI ID: " + upi;
        app.getState().setPaymentMethod(msg);
        app.show("Processing");
    }
}