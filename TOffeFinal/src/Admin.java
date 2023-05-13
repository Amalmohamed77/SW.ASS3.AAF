import java.util.*;

public class Admin {
    // The username and password fields hold the admin's login credentials
    private String username;
    private String password;
    private boolean isRegistered;
    private String OTP;
    private boolean isAuthenticated;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
        this.isRegistered = false;
        this.isAuthenticated = false;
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

    public boolean register() {
        // TODO: Implement the logic to send OTP to admin's registered email/phone number
        this.isRegistered = true;
        return true;
    }

    public boolean verifyOTP(String OTP) {
        if (!this.isRegistered) {
            return false;
        }
        // TODO: Implement the logic to verify OTP and return true if it matches the sent OTP
        if (OTP.equals(this.OTP)) {
            this.isAuthenticated = true;
            return true;
        }
        return false;
    }

    public boolean login() {
        // TODO: Implement the logic to send OTP to admin's registered email/phone number
        return true;
    }

    public boolean authenticate(String OTP) {
        if (!this.isAuthenticated) {
            return false;
        }
        // TODO: Implement the logic to verify OTP and return true if it matches the sent OTP
        return OTP.equals(this.OTP);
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