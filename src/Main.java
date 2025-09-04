import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        CashierAccountManager.loadAccountsFromFile();
        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}
