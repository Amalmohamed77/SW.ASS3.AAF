//public class Customer {
//}

import java.util.*;

public class Customer {
    // The name, phone, and loyaltyPoints fields hold the customer's personal information and loyalty points balance
    private String name;
    private String phone;
    private double loyaltyPoints;

    // The shoppingCart map holds the items in the customer's shopping cart, with their corresponding quantities
    private Map<Item, Integer> shoppingCart;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.loyaltyPoints = 0.0;
        this.shoppingCart = new HashMap<>();
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Map<Category, Map<Brand, List<Item>>> viewCatalog() {
        // TODO: Implement the logic to retrieve the catalog of items from the online store
        return null;
    }

    public void addToCart(Item item, int quantity) {
        // TODO: Implement the logic to add the specified item and quantity to the shopping cart
    }

    public Map<Item, Integer> viewCart() {
        // TODO: Implement the logic to retrieve the contents of the shopping cart
        return null;
    }

    public void clearCart() {
        // TODO: Implement the logic to clear the contents of the shopping cart
    }

    public Order placeOrder(PaymentMethod paymentMethod, Address address) {
        // TODO: Implement the logic to place an order for the items in the shopping cart, using the specified payment method and address
        return null;
    }

    public void addLoyaltyPoints(double points) {
        this.loyaltyPoints += points;
    }

    public void manageAccount() {
        // TODO: Implement the logic to allow the customer to manage their account, such as changing their name or phone number
    }
}
