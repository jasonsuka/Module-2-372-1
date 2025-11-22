import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankBalanceApp extends JFrame {

    // Variables to hold the balance
    private double currentBalance = 0.0;
    
    // GUI Components
    private JLabel balanceLabel;
    private JTextField amountField;
    private JPanel mainPanel;

    public BankBalanceApp() {
        // 1. Setup the Frame
        setTitle("GUI Bank Balance Application");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // 2. Requirement: Obtain initial balance from user
        // We use a dialog box to get the starting money
        String initialInput = JOptionPane.showInputDialog(this, "Enter initial bank balance:");
        try {
            if (initialInput != null && !initialInput.isEmpty()) {
                currentBalance = Double.parseDouble(initialInput);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input. Balance set to 0.");
            currentBalance = 0.0;
        }

        // 3. Create the JPanel (Requirement)
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 1, 10, 10)); // Grid layout for neatness

        // Create Components
        JLabel instructionLabel = new JLabel("Enter amount to Deposit or Withdraw:", SwingConstants.CENTER);
        amountField = new JTextField();
        
        // Display current balance
        balanceLabel = new JLabel("Current Balance: $" + String.format("%.2f", currentBalance), SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Requirement: JButtons
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton exitButton = new JButton("Exit");

        // 4. Add ActionListeners (Requirement)
        
        // Deposit Logic
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateBalance(true);
            }
        });

        // Withdraw Logic
        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateBalance(false);
            }
        });

        // Exit Logic
        exitButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Final Balance: $" + String.format("%.2f", currentBalance));
            System.exit(0);
        });

        // Add components to the panel
        mainPanel.add(balanceLabel);
        mainPanel.add(instructionLabel);
        mainPanel.add(amountField);
        mainPanel.add(depositButton);
        mainPanel.add(withdrawButton);
        
        // Add exit button at the bottom using BorderLayout on the frame
        add(mainPanel, BorderLayout.CENTER);
        add(exitButton, BorderLayout.SOUTH);
    }

    // Helper method to handle math and validation
    private void updateBalance(boolean isDeposit) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            
            if (amount < 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive number.");
                return;
            }

            if (isDeposit) {
                currentBalance += amount;
            } else {
                if (amount > currentBalance) {
                    JOptionPane.showMessageDialog(this, "Insufficient funds!");
                    return;
                }
                currentBalance -= amount;
            }

            // Update the display
            balanceLabel.setText("Current Balance: $" + String.format("%.2f", currentBalance));
            amountField.setText(""); // Clear the text box

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        // Run the GUI
        SwingUtilities.invokeLater(() -> {
            new BankBalanceApp().setVisible(true);
        });
    }
}