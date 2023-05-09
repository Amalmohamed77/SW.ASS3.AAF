public class Item {
    private String name;
    private int itemID;
    private double price;
    private String description;
    private Category category;
    private Brand brand;

    public Item(String name, int itemID, double price, String description, Category category, Brand brand) {
        this.name = name;
        this.itemID = itemID;
        this.price = price;
        this.description = description;
        this.category = category;
        this.brand = brand;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getItemID() {
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }
}
