import javax.swing.*;

public class PasswordGui {
    public static void main(String[] args) {
        PasswordStorage store = new PasswordStorage();

        JFrame frame = new JFrame("Password Strength Checker");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField passwordField = new JTextField(20);
        JButton checkButton = new JButton("Check Password");
        JButton showStoredButton = new JButton("Show Stored Hashes");

        JLabel strengthLabel = new JLabel("Strength: ");
        JLabel timeLabel = new JLabel("Estimated Crack Time: ");
        JLabel encryptedLabel = new JLabel("Encrypted: ");
        JLabel rawLabel = new JLabel("Raw: ");

        JTextArea storedArea = new JTextArea(5, 30);
        storedArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(storedArea);

        checkButton.addActionListener(e -> {
            Password password = new Password(passwordField.getText());
            store.add(password.getEncrypted());

            String strength = PasswordChecker.evaluateStrength(password);
            double days = PasswordChecker.estimateCrackTimeDays(password);

            String encrypted = password.getEncrypted();
            String preview = encrypted.length() > 16 ? encrypted.substring(0, 16) + "..." : encrypted;

            strengthLabel.setText("Strength: " + strength);
            timeLabel.setText(String.format("Estimated Crack Time: %.2f days", days));
            encryptedLabel.setText("Encrypted: " + preview);
            rawLabel.setText("Raw: " + password.getRaw());
        });

        showStoredButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (String hash : store.getAll()) {
                String preview = hash.length() > 16 ? hash.substring(0, 16) + "..." : hash;
                sb.append(preview).append("\n");
            }
            storedArea.setText(sb.toString());
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Enter Password:"));
        panel.add(passwordField);
        panel.add(checkButton);
        panel.add(showStoredButton);
        panel.add(strengthLabel);
        panel.add(timeLabel);
        panel.add(encryptedLabel);
        panel.add(rawLabel);
        panel.add(scrollPane);

        frame.add(panel);
        frame.setVisible(true);
    }
}
