import javax.swing.*;
import java.awt.*;

/**
 * PaymentChoicePanel.java
 * Lets user pick Card, UPI, Wallet, EMI, or COD.
 * (NOW STYLED WITH THEME)
 */
public class PaymentChoicePanel extends JPanel {
    PaymentGatewayMain app;

    public PaymentChoicePanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(10, 20)); // Added more vertical gap
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title ---
        JLabel lbl = new JLabel("Select Payment Method", SwingConstants.CENTER);
        // THEME: Apply subheader font and text color
        lbl.setFont(Theme.FONT_SUBHEADER);
        lbl.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(lbl, BorderLayout.NORTH);

        // --- 2. Button Grid ---
        // 3 rows, 2 columns with 12px gaps is great
        JPanel grid = new JPanel(new GridLayout(3, 2, 12, 12));
        grid.setBackground(Theme.COLOR_BACKGROUND); // THEME: Match background

        // Create buttons
        JButton cardBtn = new JButton("💳 Credit/Debit Card");
        JButton upiBtn = new JButton("📱 UPI (Apps / ID)");
        JButton walletBtn = new JButton("💼 Wallet");
        JButton emiBtn = new JButton("📅 EMI / PayLater");
        JButton codBtn = new JButton("📦 Cash on Delivery (COD)");
        JButton backBtn = new JButton("Back");

        // --- 3. Style Buttons ---
        
        // Style all payment option buttons as primary actions
        for (JButton b : new JButton[]{cardBtn, upiBtn, walletBtn, emiBtn, codBtn}) {
            b.setFont(Theme.FONT_BUTTON);
            b.setBackground(Theme.COLOR_PRIMARY);
            b.setForeground(Theme.COLOR_PRIMARY_TEXT);
            b.setOpaque(true);
            b.setBorderPainted(false);
            // Add a bit of padding inside the button
            b.setMargin(new Insets(10, 10, 10, 10));
        }
        
        // Style the back button as a secondary action (flat)
        backBtn.setFont(Theme.FONT_BUTTON);
        backBtn.setForeground(Theme.COLOR_PRIMARY);
        backBtn.setOpaque(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);


        // --- 4. Add Action Listeners ---
        
        // **FIX: Use the setPaymentMethod() setter from PaymentState**
        
        cardBtn.addActionListener(e -> {
            app.getState().setPaymentMethod("Credit/Debit Card");
            app.show("Card");
        });
        
        upiBtn.addActionListener(e -> {
            app.getState().setPaymentMethod("UPI");
            app.show("UPI");
        });
        
        walletBtn.addActionListener(e -> {
            app.getState().setPaymentMethod("Wallet");
            app.show("Wallet");
        });
        
        emiBtn.addActionListener(e -> {
            app.getState().setPaymentMethod("EMI");
            app.show("EMI");
        });
        
        codBtn.addActionListener(e -> {
            // **FIX: Just set the method. The confirmation panel will show the details.**
            // We also need to get the amount using the getter.
            double amount = app.getState().getOrderAmount();
            String codMessage = "Cash on Delivery (COD)\nPlease pay ₹" + String.format("%.2f", amount) + " at your door.";
            
            app.getState().setPaymentMethod(codMessage);
            app.show("Processing"); // Go to processing, which will then go to confirm
        });

        backBtn.addActionListener(e -> app.show("Home"));

        // --- 5. Add Buttons to Grid ---
        grid.add(cardBtn);
        grid.add(upiBtn);
        grid.add(walletBtn);
        grid.add(emiBtn);
        grid.add(codBtn);
        grid.add(backBtn);

        add(grid, BorderLayout.CENTER);
    }
}