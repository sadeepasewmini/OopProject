import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManagerDashboard extends JFrame {
    private PetSupplyManager petSupplyManager;

    public ManagerDashboard() {
        setTitle("Manager Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        petSupplyManager = new PetSupplyManager();

        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        JLabel titleLabel = new JLabel("The Paws Shop", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        placeComponents(buttonPanel);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(buttonPanel);
        centerPanel.add(Box.createVerticalGlue());

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void placeComponents(JPanel panel) {
        JButton viewButton = createMediumButton("View Pet Supplies");
        JButton addButton = createMediumButton("Add Pet Supply");
        JButton searchButton = createMediumButton("Search Pet Supplies");
        JButton createUserButton = createMediumButton("Create Cashier Account");
        JButton exitButton = createMediumButton("Exit");

        panel.add(viewButton);
        panel.add(addButton);
        panel.add(searchButton);
        panel.add(createUserButton);
        panel.add(exitButton);

        viewButton.addActionListener(e -> viewPetSupplies());
        addButton.addActionListener(e -> addPetSupply());
        searchButton.addActionListener(e -> searchPetSupply());
        createUserButton.addActionListener(e -> createCashierAccount());
        exitButton.addActionListener(e -> exitToLogin());
    }

    private JButton createMediumButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(100, 40));
        return button;
    }

    private void viewPetSupplies() {
        String[] columnNames = {"ID", "Name", "Category", "Price"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (PetSupply supply : petSupplyManager.getPetSupplies()) {
            model.addRow(new Object[]{supply.getId(), supply.getName(), supply.getCategory(), supply.getPrice()});
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        JOptionPane.showMessageDialog(this, scrollPane, "Pet Supplies", JOptionPane.INFORMATION_MESSAGE);
    }

    private void addPetSupply() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField priceField = new JTextField();

        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Category:"));
        panel.add(categoryField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add New Pet Supply", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText();
            String name = nameField.getText();
            String category = categoryField.getText();
            String priceInput = priceField.getText();

            try {
                double price = Double.parseDouble(priceInput);
                petSupplyManager.addPetSupply(new PetSupply(id, name, category, price));
                JOptionPane.showMessageDialog(this, "Pet supply added successfully!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid price. Please enter a numeric value.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void searchPetSupply() {

        JDialog searchDialog = new JDialog(this, "Search Pet Supplies", true);
        searchDialog.setLayout(new GridBagLayout());
        searchDialog.setSize(300, 150);
        searchDialog.setLocationRelativeTo(this);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();
        JButton searchButton = new JButton("Search");

        searchButton.addActionListener(e -> {
            String category = categoryField.getText();
            if (!category.isEmpty()) {
                List<PetSupply> result = petSupplyManager.searchPetSupplies(category);

                if (result.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "No pet supplies found for the category: " + category, "Search Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    String[] columnNames = {"ID", "Name", "Category", "Price"};
                    DefaultTableModel model = new DefaultTableModel(columnNames, 0);

                    for (PetSupply supply : result) {
                        model.addRow(new Object[]{supply.getId(), supply.getName(), supply.getCategory(), supply.getPrice()});
                    }

                    JTable table = new JTable(model);
                    JScrollPane scrollPane = new JScrollPane(table);
                    table.setFillsViewportHeight(true);

                    JOptionPane.showMessageDialog(this, scrollPane, "Search Results", JOptionPane.INFORMATION_MESSAGE);
                }
                searchDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a valid category.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        searchDialog.add(categoryLabel, gbc);

        gbc.gridx = 1;
        searchDialog.add(categoryField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        searchDialog.add(searchButton, gbc);

        searchDialog.setVisible(true);
    }

    private void createCashierAccount() {
        JDialog dialog = new JDialog(this, "Create Cashier Account", true);
        dialog.setLayout(new GridBagLayout());
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(this);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        usernameField.setToolTipText("Enter cashier username");

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        passwordField.setToolTipText("Enter cashier password");

        JButton createButton = new JButton("Create");
        JButton cancelButton = new JButton("Cancel");

        createButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (isLettersOnly(username) && isNumeric(password)) {
                CashierAccountManager.addCashierAccount(username, password);
                JOptionPane.showMessageDialog(dialog, "Cashier account created!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Invalid input: Username must be letters only, and password must be numeric.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        gbc.gridx = 0;
        gbc.gridy = 0;
        dialog.add(usernameLabel, gbc);

        gbc.gridx = 1;
        dialog.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        dialog.add(passwordLabel, gbc);

        gbc.gridx = 1;
        dialog.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        dialog.add(createButton, gbc);

        gbc.gridx = 1;
        dialog.add(cancelButton, gbc);

        dialog.setVisible(true);
    }

    private boolean isLettersOnly(String input) {
        return input != null && input.matches("[a-zA-Z]+");
    }

    private boolean isNumeric(String input) {
        return input != null && input.matches("\\d+");
    }

    private void exitToLogin() {
        dispose();
        new Login().setVisible(true);
    }
}
