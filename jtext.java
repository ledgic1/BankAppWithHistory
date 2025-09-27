import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyBankApp extends JFrame implements ActionListener {
    private double bal;
    private JLabel balLbl;
    private JTextField amtField;
    private JButton depBtn, withBtn, showBtn, exitBtn;
    private JTextArea histArea;

    public MyBankApp() {
        setTitle("My Bank App");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10,10));

        // Balance label at top
        balLbl = new JLabel("Balance: $0.0", SwingConstants.CENTER);
        panel.add(balLbl, BorderLayout.NORTH);

        // Input + buttons
        JPanel inputPanel = new JPanel();
        amtField = new JTextField(10);
        depBtn = new JButton("Deposit");
        withBtn = new JButton("Withdraw");
        showBtn = new JButton("Check Balance");
        exitBtn = new JButton("Exit");

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amtField);
        inputPanel.add(depBtn);
        inputPanel.add(withBtn);
        inputPanel.add(showBtn);
        inputPanel.add(exitBtn);

        panel.add(inputPanel, BorderLayout.CENTER);

        // Transaction history area
        histArea = new JTextArea();
        histArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(histArea);
        scroll.setBorder(BorderFactory.createTitledBorder("History"));
        panel.add(scroll, BorderLayout.SOUTH);

        add(panel);

        // Add action listeners
        depBtn.addActionListener(this);
        withBtn.addActionListener(this);
        showBtn.addActionListener(this);
        exitBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = amtField.getText();
        double amt = 0;

        try {
            if(!input.isEmpty()) {
                amt = Double.parseDouble(input);
            }

            if(e.getSource() == depBtn) {
                if(amt > 0) {
                    bal += amt;
                    balLbl.setText("Balance: $" + bal);
                    histArea.append("Added $" + amt + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Enter positive number.");
                }

            } else if(e.getSource() == withBtn) {
                if(amt > 0 && amt <= bal) {
                    bal -= amt;
                    balLbl.setText("Balance: $" + bal);
                    histArea.append("Withdrew $" + amt + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid withdraw amount.");
                }

            } else if(e.getSource() == showBtn) {
                JOptionPane.showMessageDialog(this, "Current balance: $" + bal);
                histArea.append("Checked balance: $" + bal + "\n");

            } else if(e.getSource() == exitBtn) {
                histArea.append("Exited app with balance: $" + bal + "\n");
                JOptionPane.showMessageDialog(this, "Final balance: $" + bal);
                System.exit(0);
            }
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Type a valid number.");
        }

        amtField.setText(""); // clear input
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyBankApp().setVisible(true));
    }
}
