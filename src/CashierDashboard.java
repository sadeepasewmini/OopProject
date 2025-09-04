import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CashierDashboard extends JFrame {
    private PetSupplyManager petSupplyManager;
    private String cashierUsername;

    public CashierDashboard(String username) {
        this.cashierUsername = username;
        setTitle("Cashier Dashboard - " + cashierUsername);
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        petSupplyManager = new PetSupplyManager();


        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);


        JLabel titleLabel = new JLabel("The Paws Shop", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH); // Add title at the top


        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10)); // 4 rows, 1 column, spacing 10px


        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        placeComponents(buttonPanel);


        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(Box.createVerticalGlue()); // Adds vertical space before the buttons
        centerPanel.add(buttonPanel);
        centerPanel.add(Box.createVerticalGlue()); // Adds vertical space after the buttons

        mainPanel.add(centerPanel, BorderLayout.CENTER); // Center the button panel

        setVisible(true);
    }

    private void placeComponents(JPanel panel) {
        JButton viewButton = createMediumButton("View Pet Supplies");
        JButton addButton = createMediumButton("Add Pet Supply");
        JButton searchButton = createMediumButton("Search Pet Supplies");
        JButton exitButton = createMediumButton("Exit");

        panel.add(viewButton);
        panel.add(addButton);
        panel.add(searchButton);
        panel.add(exitButton);

        viewButton.addActionListener(e -> viewPetSupplies());
        addButton.addActionListener(e -> addPetSupply());
        searchButton.addActionListener(e -> searchPetSupply());
        exitButton.addActionListener(e -> exitToLogin());
    }


    private JButton createMediumButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(100, 40));
        return button;
    }

    private void viewPetSupplies() {
        List<PetSupply> supplies = petSupplyManager.getPetSupplies();
        String[] columnNames = {"ID", "Name", "Category", "Price"};
        Object[][] data = new Object[supplies.size()][4];

        for (int i = 0; i < supplies.size(); i++) {
            PetSupply supply = supplies.get(i);
            data[i][0] = supply.getId();
            data[i][1] = supply.getName();
            data[i][2] = supply.getCategory();
            data[i][3] = supply.getPrice();
        }

        JTable table = new JTable(data, columnNames);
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
                double price = Double.parseDouble(priceInput); // Parse the price to double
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
                    Object[][] data = new Object[result.size()][4];

                    for (int i = 0; i < result.size(); i++) {
                        PetSupply supply = result.get(i);
                        data[i][0] = supply.getId();
                        data[i][1] = supply.getName();
                        data[i][2] = supply.getCategory();
                        data[i][3] = supply.getPrice();
                    }

                    JTable table = new JTable(data, columnNames);
                    JScrollPane scrollPane = new JScrollPane(table);
                    table.setFillsViewportHeight(true);

                    JOptionPane.showMessageDialog(this, scrollPane, "Search Results", JOptionPane.INFORMATION_MESSAGE);
                }
                searchDialog.dispose(); // Close the dialog after searching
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

    private void exitToLogin() {
        dispose(); // Close the current dashboard
        new Login().setVisible(true); // Open the login page
    }
}
