import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * HomePanel.java
 * Simple order summary and "Proceed to Payment" button.
 * (NOW STYLED WITH THEME)
 */
public class HomePanel extends JPanel {
    PaymentGatewayMain app;

    public HomePanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(20, 20));
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel title = new JLabel("🍔 FoodiePay - Checkout", SwingConstants.CENTER);
        // THEME: Apply header font and primary text color
        title.setFont(Theme.FONT_HEADER);
        title.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // --- 2. Order Summary Area ---
        JTextArea area = new JTextArea();
        area.setEditable(false);
        // THEME: Apply body font and text color
        area.setFont(Theme.FONT_BODY);
        area.setForeground(Theme.COLOR_TEXT_PRIMARY);
        // THEME: Make background blend in with the panel
        area.setBackground(Theme.COLOR_BACKGROUND);
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // **FIX: Use the getter from PaymentState**
        PaymentState s = app.getState();
        double amount = s.getOrderAmount(); // Get the amount
        
        // This is a good way to build a multi-line string
        area.setText(
            "Your Order:\n" +
            " • Margherita Pizza x1\n" +
            " • Garlic Bread x1\n" +
            " • Coke x1\n\n" +
            "Delivery: 221B Baker Street, London\n\n" +
            "Total Amount: ₹" + new DecimalFormat("#.00").format(amount)
        );
        add(area, BorderLayout.CENTER);

        // --- 3. Proceed Button ---
        JButton proceed = new JButton("Proceed to Payment");
        // THEME: Style as a primary action button
        proceed.setFont(Theme.FONT_BUTTON);
        proceed.setBackground(Theme.COLOR_PRIMARY);
        proceed.setForeground(Theme.COLOR_PRIMARY_TEXT);
        proceed.setOpaque(true);
        proceed.setBorderPainted(false);
        
        // This navigation logic is correct!
        proceed.addActionListener(e -> app.show("Choice"));
        
        // Put the button in a panel to prevent it from stretching full-width
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Theme.COLOR_BACKGROUND); // THEME: Match background
        buttonPanel.add(proceed);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
}