import java.util.*;

public class OnlineStore {
    private List<Customer> customers;
    private List<Item> items;
    private List<Brand> brands;
    private List<Category> categories;
    private List<Order> orders;
    private Admin admin;
    private LoyaltyPointScheme loyaltyPointScheme;
    private User currentUser;

    public OnlineStore() {
        customers = new ArrayList<>();
        items = new ArrayList<>();
        brands = new ArrayList<>();
        categories = new ArrayList<>();
        orders = new ArrayList<>();
        admin = new Admin("admin", "password");
        loyaltyPointScheme = new LoyaltyPointScheme(1.0, 0.01);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public List<Brand> getBrands() {
        return brands;
    }

    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public LoyaltyPointScheme getLoyaltyPointScheme() {
        return loyaltyPointScheme;
    }

    public void setLoyaltyPointScheme(LoyaltyPointScheme loyaltyPointScheme) {
        this.loyaltyPointScheme = loyaltyPointScheme;
    }

    public Customer registerCustomer(String username, String password, String firstName, String lastName, Address address, String email, String Phone) {
        Customer customer = new Customer(username,  password,firstName,lastName, address,email,Phone);
        customers.add(customer);
        return customer;
    }

    public Customer login(String email, String password) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email) && customer.getPassword().equals(password)) {
                return customer;
            }
        }
        return null;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    public void removeBrand(Brand brand) {
        brands.remove(brand);
    }

    public void addCategory(Category category) {
        categories.add(category);
    }

    public void removeCategory(Category category) {
        categories.remove(category);
    }

    public void placeOrder(int id, Customer customer, List<OrderItem> items, PaymentMethod paymentMethod,
                           Address shippingAddress) {
        Order order = new Order(id,customer, items, paymentMethod,shippingAddress);
        orders.add(order);
        customer.addOrder(order);
    }

    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Order order : orders) {
            totalRevenue += order.getTotalPrice();
        }
        return totalRevenue;
    }

    public int calculateTotalItemsSold() {
        int totalItemsSold = 0;
        for (Order order : orders) {
            for (OrderItem orderItem : order.getOrderItems()) {
                totalItemsSold += orderItem.getQuantity();
            }
        }
        return totalItemsSold;
    }

    public int calculateTotalOrders() {
        return orders.size();
    }

}
