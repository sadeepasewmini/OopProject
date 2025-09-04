import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class CashierAccountManager {
    private static final Map<String, String> cashierAccounts = new HashMap<>();
    private static final String FILE_NAME = "cashier_accounts.txt";


    public static void addCashierAccount(String username, String password) {
        cashierAccounts.put(username, password);
        saveAccountsToFile();
    }


    public static boolean validateLogin(String username, String password) {
        loadAccountsFromFile();
        return password.equals(cashierAccounts.get(username));
    }


    private static void saveAccountsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Map.Entry<String, String> entry : cashierAccounts.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving accounts to file: " + e.getMessage());
        }
    }


    public static void loadAccountsFromFile() {
        cashierAccounts.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No account file found. A new file will be created.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    cashierAccounts.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading accounts from file: " + e.getMessage());
        }
    }


    public static boolean isUsernameTaken(String username) {
        loadAccountsFromFile();
        return cashierAccounts.containsKey(username);
    }
}
