import javax.swing.*;
import java.awt.*;

/**
 * PaymentGatewayMain.java
 * Main application class that builds the window and switches between panels.
 */
public class PaymentGatewayMain {
    
    // ... (all your other variables are perfect) ...
    JFrame frame;
    CardLayout cardLayout;
    JPanel mainPanel;

    HomePanel homePanel;
    PaymentChoicePanel choicePanel;
    CardPaymentPanel cardPanel;
    UpiPaymentPanel upiPanel;
    WalletPaymentPanel walletPanel;
    EmiPaymentPanel emiPanel;
    ProcessingPanel processingPanel;
    ConfirmationPanel confirmationPanel;

    PaymentState state;

    public PaymentGatewayMain() {
        state = new PaymentState();

        frame = new JFrame("FoodiePay - Realistic Payment Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(620, 540);
        frame.setLocationRelativeTo(null);

        // Set the frame's content pane background. This helps avoid "flashing"
        // of the default gray color when resizing.
        frame.getContentPane().setBackground(Theme.COLOR_BACKGROUND);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // **NEW:** Set the background color for the main container panel
        // This will be the "page" color behind all your other panels.
        mainPanel.setBackground(Theme.COLOR_BACKGROUND);

        // ... (rest of your panel creation code is perfect) ...
        homePanel = new HomePanel(this);
        choicePanel = new PaymentChoicePanel(this);
        cardPanel = new CardPaymentPanel(this);
        upiPanel = new UpiPaymentPanel(this);
        walletPanel = new WalletPaymentPanel(this);
        emiPanel = new EmiPaymentPanel(this);
        processingPanel = new ProcessingPanel(this);
        confirmationPanel = new ConfirmationPanel(this);
        
        mainPanel.add(homePanel, "Home");
        mainPanel.add(choicePanel, "Choice");
        mainPanel.add(cardPanel, "Card");
        mainPanel.add(upiPanel, "UPI");
        mainPanel.add(walletPanel, "Wallet");
        mainPanel.add(emiPanel, "EMI");
        mainPanel.add(processingPanel, "Processing");
        mainPanel.add(confirmationPanel, "Confirm");

        frame.add(mainPanel);
        show("Home");
        frame.setVisible(true);
    }
    
    // ... (show method and getState method are perfect) ...
    public void show(String key) {
        if (key.equals("Processing")) {
            processingPanel.startProcessing();
        } else if (key.equals("Confirm")) {
            confirmationPanel.updateConfirmation();
        }
        cardLayout.show(mainPanel, key);
    }

    public PaymentState getState() {
        return state;
    }

    public static void main(String[] args) {
        // This is good!
        SwingUtilities.invokeLater(() -> new PaymentGatewayMain());
    }
}