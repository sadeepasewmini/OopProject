import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public Login() {
        setTitle("Login");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(230, 230, 250));
        add(panel);

        placeComponents(panel);

        setVisible(true);
    }

    private void placeComponents(JPanel panel) {

        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(176, 196, 222));
        JLabel logoLabel = new JLabel();


        ImageIcon logoIcon = new ImageIcon("Logo2019.png");
        Image logoImage = logoIcon.getImage().getScaledInstance(300, 150, Image.SCALE_SMOOTH);
        logoLabel.setIcon(new ImageIcon(logoImage));
        logoPanel.add(logoLabel);

        panel.add(logoPanel, BorderLayout.NORTH);


        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(new Color(245, 245, 245));

        // Add the WELCOME title
        JLabel welcomeLabel = new JLabel("WELCOME", SwingConstants.CENTER);
        welcomeLabel.setBounds(70, 10, 260, 40);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 25));
        welcomeLabel.setForeground(new Color(72, 61, 139));
        formPanel.add(welcomeLabel);

        JLabel userLabel = new JLabel("User:");
        userLabel.setBounds(50, 70, 80, 25);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(userLabel);

        usernameField = new JTextField(20);
        usernameField.setBounds(150, 70, 180, 30);
        formPanel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 110, 80, 25);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 110, 180, 30);
        formPanel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 160, 100, 35);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(new Color(100, 149, 237));
        loginButton.setForeground(Color.WHITE);
        formPanel.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (authenticate(username, password)) {
                    if (username.equals("paws")) {
                        new ManagerDashboard().setVisible(true);
                    } else {
                        new CashierDashboard(username).setVisible(true);
                    }
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        panel.add(formPanel, BorderLayout.CENTER);
    }

    private boolean authenticate(String username, String password) {
        return (username.equals("paws") && password.equals("123")) ||
                CashierAccountManager.validateLogin(username, password);
    }

    public static void main(String[] args) {
        new Login();
    }
}
