public class PetSupply {
    private String id;
    private String name;
    private String category;
    private double price;


    public PetSupply(String id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }


    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s, Category: %s, Price: %.2f", id, name, category, price);
    }
}
