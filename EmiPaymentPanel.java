import javax.swing.*;
import java.awt.*;
// We don't need java.awt.event.* if we use lambdas,
// but it's fine to keep.

/**
 * EmiPaymentPanel.java
 * A panel for selecting EMI (Equated Monthly Installment) options.
 * (NOW STYLED WITH THEME & VALIDATION)
 */
public class EmiPaymentPanel extends JPanel {

    private PaymentGatewayMain mainApp;

    // Keep references to components we need to access later
    private JComboBox<String> bankBox;
    private JComboBox<String> tenureBox;
    private JTextField rateField;
    private JTextField emiField;

    public EmiPaymentPanel(PaymentGatewayMain mainApp) {
        this.mainApp = mainApp;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(20, 20));
        setBackground(Theme.COLOR_BACKGROUND);
        setBorder(Theme.PADDING_PANEL);

        // --- 1. Title ---
        JLabel title = new JLabel("📅 EMI / Pay Later Options", JLabel.CENTER);
        // THEME: Apply theme font and color
        title.setFont(Theme.FONT_SUBHEADER);
        title.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // --- 2. Center Form Panel ---
        JPanel centerPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        centerPanel.setBackground(Theme.COLOR_BACKGROUND);

        // -- Bank Row --
        JLabel bankLabel = new JLabel("Select Bank:");
        bankLabel.setFont(Theme.FONT_LABEL);
        bankLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        centerPanel.add(bankLabel);

        String[] banks = {"HDFC Bank", "ICICI Bank", "SBI Bank", "Axis Bank", "Kotak Bank"};
        bankBox = new JComboBox<>(banks);
        bankBox.setFont(Theme.FONT_BODY);
        centerPanel.add(bankBox);

        // -- Tenure Row --
        JLabel tenureLabel = new JLabel("Tenure (in months):");
        tenureLabel.setFont(Theme.FONT_LABEL);
        tenureLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        centerPanel.add(tenureLabel);

        String[] tenureOptions = {"3", "6", "9", "12"};
        tenureBox = new JComboBox<>(tenureOptions);
        tenureBox.setFont(Theme.FONT_BODY);
        centerPanel.add(tenureBox);

        // -- Rate Row --
        JLabel rateLabel = new JLabel("Interest Rate (% total):");
        rateLabel.setFont(Theme.FONT_LABEL);
        rateLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        centerPanel.add(rateLabel);

        rateField = new JTextField("12"); // Default 12%
        rateField.setFont(Theme.FONT_BODY);
        rateField.setBorder(Theme.BORDER_FIELD);
        centerPanel.add(rateField);

        // -- EMI Row --
        JLabel emiLabel = new JLabel("Monthly EMI (approx):");
        emiLabel.setFont(Theme.FONT_LABEL);
        emiLabel.setForeground(Theme.COLOR_TEXT_SECONDARY);
        centerPanel.add(emiLabel);

        emiField = new JTextField();
        emiField.setEditable(false); // Good!
        emiField.setFont(Theme.FONT_BODY);
        emiField.setBorder(Theme.BORDER_FIELD);
        centerPanel.add(emiField);

        // -- Calculate Button Row --
        centerPanel.add(new JLabel("")); // Empty spacer

        JButton calcBtn = new JButton("💰 Calculate EMI");
        calcBtn.setFont(Theme.FONT_BUTTON);
        calcBtn.setBackground(Theme.COLOR_PRIMARY);
        calcBtn.setForeground(Theme.COLOR_PRIMARY_TEXT);
        calcBtn.setOpaque(true);
        calcBtn.setBorderPainted(false);
        calcBtn.addActionListener(e -> onCalculateEMI());
        centerPanel.add(calcBtn);

        add(centerPanel, BorderLayout.CENTER);

        // --- 3. Bottom Button Panel ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(Theme.COLOR_BACKGROUND);

        // -- Back Button (Secondary) --
        JButton backBtn = new JButton("Back");
        backBtn.setFont(Theme.FONT_BUTTON);
        backBtn.setForeground(Theme.COLOR_PRIMARY);
        backBtn.setOpaque(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.addActionListener(e -> mainApp.show("Choice"));

        // -- Pay Button (Primary) --
        JButton payBtn = new JButton("Pay Now");
        payBtn.setFont(Theme.FONT_BUTTON);
        payBtn.setBackground(Theme.COLOR_PRIMARY);
        payBtn.setForeground(Theme.COLOR_PRIMARY_TEXT);
        payBtn.setOpaque(true);
        payBtn.setBorderPainted(false);
        payBtn.addActionListener(e -> onPay());

        bottomPanel.add(backBtn);
        bottomPanel.add(payBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Helper method called when "Calculate EMI" is clicked
     * (UPDATED with validation to prevent crashes)
     */
    private void onCalculateEMI() {
        try {
            double total = mainApp.getState().getOrderAmount();
            
            // --- VALIDATION STEP ---
            // Get the text and remove whitespace
            String rateText = rateField.getText().trim();
            
            // Check if the field is empty
            if (rateText.isEmpty()) {
                JOptionPane.showMessageDialog(mainApp, "Please enter an interest rate.", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Stop the method here
            }
            // --- END VALIDATION ---

            // Now it's safe to parse the number
            double rate = Double.parseDouble(rateText);
            
            int months = Integer.parseInt((String) tenureBox.getSelectedItem());

            // This calculation is correct
            double totalInterest = total * (rate / 100);
            double emi = (total + totalInterest) / months;
            
            emiField.setText("₹" + String.format("%.2f", emi));
            
        } catch (NumberFormatException ex) {
            // This catch block now handles cases like "abc" or "12.a"
            JOptionPane.showMessageDialog(mainApp, "Please enter a valid number for interest rate (e.g., 12).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Helper method called when "Pay Now" is clicked
     */
    private void onPay() {
        String bank = (String) bankBox.getSelectedItem();
        String tenure = (String) tenureBox.getSelectedItem();
        String emi = emiField.getText();

        if (emi.isEmpty()) {
            JOptionPane.showMessageDialog(mainApp, "Please calculate EMI first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return; // Stop here
        }

        String paymentDetails = "Paid with EMI: " + bank + " (" + tenure + " months)";
        mainApp.getState().setPaymentMethod(paymentDetails);
        
        mainApp.show("Processing");
    }
}