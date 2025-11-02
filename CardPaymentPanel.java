import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * CardPaymentPanel.java
 * Simple form for card payment with beginner-friendly validation.
 * (NOW STYLED WITH THEME)
 */
public class CardPaymentPanel extends JPanel {
    PaymentGatewayMain app;

    // Keep references to fields for validation
    JTextField nameField;
    JTextField cardField;
    JTextField expiryField;
    JPasswordField cvvField;

    public CardPaymentPanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use a 20px gap for more breathing room
        setLayout(new BorderLayout(20, 20));
        // THEME: Use padding and background from our Theme class
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel title = new JLabel("Enter Card Details", SwingConstants.CENTER);
        // THEME: Use header font and text color
        title.setFont(Theme.FONT_SUBHEADER);
        title.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // --- 2. Form Panel ---
        // We use a 10px gap between form rows/columns
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        // THEME: Make the form panel's background match the main panel
        form.setBackground(Theme.COLOR_BACKGROUND);

        // -- Card Holder Row --
        JLabel nameLabel = new JLabel("Card Holder Name:");
        nameLabel.setFont(Theme.FONT_LABEL); // THEME: Style the label
        nameLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        form.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(Theme.FONT_BODY); // THEME: Style the text field
        nameField.setBorder(Theme.BORDER_FIELD);
        form.add(nameField);

        // -- Card Number Row --
        JLabel cardLabel = new JLabel("Card Number (16 digits):");
        cardLabel.setFont(Theme.FONT_LABEL); // THEME: Style the label
        cardLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        form.add(cardLabel);

        cardField = new JTextField();
        cardField.setFont(Theme.FONT_BODY); // THEME: Style the text field
        cardField.setBorder(Theme.BORDER_FIELD);
        form.add(cardField);

        // -- Expiry Row --
        JLabel expiryLabel = new JLabel("Expiry (MM/YY):");
        expiryLabel.setFont(Theme.FONT_LABEL); // THEME: Style the label
        expiryLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        form.add(expiryLabel);

        expiryField = new JTextField();
        expiryField.setFont(Theme.FONT_BODY); // THEME: Style the text field
        expiryField.setBorder(Theme.BORDER_FIELD);
        form.add(expiryField);

        // -- CVV Row --
        JLabel cvvLabel = new JLabel("CVV (3 digits):");
        cvvLabel.setFont(Theme.FONT_LABEL); // THEME: Style the label
        cvvLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        form.add(cvvLabel);

        cvvField = new JPasswordField();
        cvvField.setFont(Theme.FONT_BODY); // THEME: Style the text field
        cvvField.setBorder(Theme.BORDER_FIELD);
        form.add(cvvField);
        
        // We don't need the empty spacer labels anymore
        add(form, BorderLayout.CENTER);

        // --- 3. Bottom Button Panel ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.COLOR_BACKGROUND); // THEME: Match background

        // -- Back Button (Secondary Action) --
        JButton back = new JButton("Back");
        back.setFont(Theme.FONT_BUTTON);
        // THEME: Make it look like a "flat" button or link
        back.setForeground(Theme.COLOR_PRIMARY);
        back.setOpaque(false);
        back.setContentAreaFilled(false);
        back.setBorderPainted(false);
        back.addActionListener(e -> app.show("Choice"));

        // -- Pay Button (Primary Action) --
        // Use the getter from PaymentState
        double amount = app.getState().getOrderAmount(); 
        JButton pay = new JButton("Pay ₹" + new DecimalFormat("#.00").format(amount));
        
        // THEME: Style as a primary button
        pay.setFont(Theme.FONT_BUTTON);
        pay.setBackground(Theme.COLOR_PRIMARY);
        pay.setForeground(Theme.COLOR_PRIMARY_TEXT);
        pay.setOpaque(true); // Needed on Mac
        pay.setBorderPainted(false); // Flat modern look
        
        pay.addActionListener(e -> onPay()); // Call a separate method

        bottom.add(back);
        bottom.add(pay);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Called when the "Pay" button is clicked.
     * Contains the validation logic.
     */
    private void onPay() {
        String name = nameField.getText().trim();
        String card = cardField.getText().trim();
        String expiry = expiryField.getText().trim();
        String cvv = new String(cvvField.getPassword()).trim();

        // Validation logic (this was already good!)
        if (name.isEmpty() || card.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all card fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (card.length() != 16 || !card.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Card number must be 16 digits.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!cvv.matches("\\d{3}")) {
            JOptionPane.showMessageDialog(this, "CVV must be 3 digits.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Use the setter from PaymentState
        app.getState().setPaymentMethod("Paid with Card ending " + card.substring(card.length() - 4));
        app.show("Processing");
    }
}