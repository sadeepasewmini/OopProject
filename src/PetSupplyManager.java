import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PetSupplyManager {
    private List<PetSupply> petSupplies;
    private static final String FILE_NAME = "pet_supplies.txt";

    public PetSupplyManager() {
        petSupplies = new ArrayList<>();
        loadPetSuppliesFromFile();
    }


    public void addPetSupply(PetSupply supply) {
        petSupplies.add(supply);
        savePetSuppliesToFile();
    }


    public List<PetSupply> getPetSupplies() {
        return petSupplies;
    }


    public List<PetSupply> searchPetSupplies(String category) {
        List<PetSupply> results = new ArrayList<>();
        for (PetSupply supply : petSupplies) {
            if (supply.getCategory().equalsIgnoreCase(category)) {
                results.add(supply);
            }
        }
        return results;
    }


    private void savePetSuppliesToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (PetSupply supply : petSupplies) {
                // Save ID, name, category, and price to the file
                writer.write(supply.getId() + ":" + supply.getName() + ":" + supply.getCategory() + ":" + supply.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving pet supplies to file: " + e.getMessage());
        }
    }


    private void loadPetSuppliesFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No supplies file found. A new file will be created.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    String category = parts[2];
                    double price = Double.parseDouble(parts[3]);
                    petSupplies.add(new PetSupply(id, name, category, price));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading pet supplies from file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing price from file: " + e.getMessage());
        }
    }


    public boolean isSupplyExists(String id) {
        for (PetSupply supply : petSupplies) {
            if (supply.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
