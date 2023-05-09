//public class Admin {
//}

public class Admin {
    // The username and password fields hold the admin's login credentials
    private String username;
    private String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void addCategory(Category category) {
        // TODO: Implement the logic to add a new category to the catalog
    }

    public void removeCategory(Category category) {
        // TODO: Implement the logic to remove a category from the catalog
    }

    public void addBrand(Brand brand) {
        // TODO: Implement the logic to add a new brand to the catalog
    }

    public void removeBrand(Brand brand) {
        // TODO: Implement the logic to remove a brand from the catalog
    }

    public void addItem(Item item, Category category, Brand brand) {
        // TODO: Implement the logic to add a new item to the catalog, under the specified category and brand
    }

    public void removeItem(Item item, Category category, Brand brand) {
        // TODO: Implement the logic to remove an item from the catalog, under the specified category and brand
    }

    public void setLoyaltyPointsScheme(double earningRate, double redemptionRate) {
        // TODO: Implement the logic to set the loyalty points earning and redemption rates for the online store
    }
}
