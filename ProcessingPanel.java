import javax.swing.*;
import java.awt.*;
// javax.swing.Timer is included in javax.swing.*

/**
 * ProcessingPanel.java
 * Shows a progress bar and then automatically goes to confirmation.
 * (NOW STYLED WITH THEME)
 */
public class ProcessingPanel extends JPanel {
    PaymentGatewayMain app;
    JProgressBar bar;
    JLabel label;
    Timer timer; // Keep a reference to the timer to stop it

    public ProcessingPanel(PaymentGatewayMain app) {
        this.app = app;
        build();
    }

    private void build() {
        // THEME: Use standard layout gaps and theme styling
        setLayout(new BorderLayout(10, 20));
        setBorder(Theme.PADDING_PANEL);
        setBackground(Theme.COLOR_BACKGROUND);

        // --- 1. Title Label ---
        label = new JLabel("Processing payment...", SwingConstants.CENTER);
        // THEME: Apply subheader font and text color
        label.setFont(Theme.FONT_SUBHEADER);
        label.setForeground(Theme.COLOR_TEXT_PRIMARY);
        add(label, BorderLayout.NORTH);

        // --- 2. Progress Bar ---
        bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        bar.setFont(Theme.FONT_BODY);
        // THEME: Style the progress bar
        bar.setForeground(Theme.COLOR_SUCCESS); // The color of the bar itself
        bar.setBackground(Theme.COLOR_BORDER);  // The color of the track
        bar.setBorder(BorderFactory.createLineBorder(Theme.COLOR_BORDER));
        add(bar, BorderLayout.CENTER);

        // --- 3. Bottom Panel (for Cancel button) ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Theme.COLOR_BACKGROUND); // THEME: Match background

        JButton cancel = new JButton("Cancel");
        // THEME: Style as a secondary/flat button
        cancel.setFont(Theme.FONT_BUTTON);
        cancel.setForeground(Theme.COLOR_PRIMARY);
        cancel.setOpaque(false);
        cancel.setContentAreaFilled(false);
        cancel.setBorderPainted(false);
        
        cancel.addActionListener(e -> {
            if (timer != null) {
                timer.stop(); // Stop the timer if we cancel
            }
            app.show("Choice");
        });
        
        bottom.add(cancel);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Starts a fake processing task (~3 sec) and then shows confirmation.
     * This is called by PaymentGatewayMain every time this panel is shown.
     */
    public void startProcessing() {
        bar.setValue(0);
        label.setText("Processing payment... Please wait");

        // Stop any previous timer just in case
        if (timer != null) {
            timer.stop();
        }

        // Timer runs every 60ms
        timer = new Timer(60, null); // 60ms delay
        final int[] progress = {0};
        
        timer.addActionListener(evt -> {
            progress[0] += 2; // Increment by 2 (50 steps * 60ms = 3000ms = 3s)
            bar.setValue(progress[0]);

            if (progress[0] >= 100) {
                timer.stop(); // Stop this timer

                // ** --- IMPORTANT LOGIC FIX --- **
                // This panel's job is to set the status and generate an ID.
                
                // 1. Set the payment status to SUCCESS
                app.getState().setPaymentStatus("SUCCESS");

                // 2. Generate a transaction ID (if one doesn't exist)
                if (app.getState().getTransactionId() == null || app.getState().getTransactionId().isEmpty()) {
                    app.getState().generateTransactionId();
                }
                
                // 3. Navigate to the confirmation screen
                // The confirmation panel will read the state and build the message.
                app.show("Confirm");
            }
        });
        timer.start();
    }
}