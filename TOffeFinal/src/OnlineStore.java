import java.util.*;

/**
 * The type Online store.
 */
public class OnlineStore {
    private List<Customer> customers;
    private List<Item> items;
    private List<Brand> brands;
    private List<Category> categories;
    private List<Order> orders;
    private Admin admin;
    private LoyaltyPointScheme loyaltyPointScheme;
    private User currentUser;

    /**
     * Instantiates a new Online store.
     */
    public OnlineStore() {
        customers = new ArrayList<>();
        items = new ArrayList<>();
        brands = new ArrayList<>();
        categories = new ArrayList<>();
        orders = new ArrayList<>();
        admin = new Admin("admin", "password");
        loyaltyPointScheme = new LoyaltyPointScheme(1.0, 0.01);
    }

    /**
     * Gets customers.
     *
     * @return the customers
     */
    public List<Customer> getCustomers() {
        return customers;
    }

    /**
     * Sets customers.
     *
     * @param customers the customers
     */
    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public List<Item> getItems() {
        return items;
    }

    /**
     * Sets items.
     *
     * @param items the items
     */
    public void setItems(List<Item> items) {
        this.items = items;
    }

    /**
     * Gets brands.
     *
     * @return the brands
     */
    public List<Brand> getBrands() {
        return brands;
    }

    /**
     * Sets brands.
     *
     * @param brands the brands
     */
    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    /**
     * Gets categories.
     *
     * @return the categories
     */
    public List<Category> getCategories() {
        return categories;
    }

    /**
     * Sets categories.
     *
     * @param categories the categories
     */
    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    /**
     * Gets orders.
     *
     * @return the orders
     */
    public List<Order> getOrders() {
        return orders;
    }

    /**
     * Sets orders.
     *
     * @param orders the orders
     */
    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Gets admin.
     *
     * @return the admin
     */
    public Admin getAdmin() {
        return admin;
    }

    /**
     * Sets admin.
     *
     * @param admin the admin
     */
    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    /**
     * Gets loyalty point scheme.
     *
     * @return the loyalty point scheme
     */
    public LoyaltyPointScheme getLoyaltyPointScheme() {
        return loyaltyPointScheme;
    }

    /**
     * Sets loyalty point scheme.
     *
     * @param loyaltyPointScheme the loyalty point scheme
     */
    public void setLoyaltyPointScheme(LoyaltyPointScheme loyaltyPointScheme) {
        this.loyaltyPointScheme = loyaltyPointScheme;
    }

    /**
     * Register customer customer.
     *
     * @param username  the username
     * @param password  the password
     * @param firstName the first name
     * @param lastName  the last name
     * @param address   the address
     * @param email     the email
     * @param Phone     the phone
     * @return the customer
     */
    public Customer registerCustomer(String username, String password, String firstName, String lastName, Address address, String email, String Phone) {
        Customer customer = new Customer(username,  password,firstName,lastName, address,email,Phone);
        customers.add(customer);
        return customer;
    }

    /**
     * Login customer.
     *
     * @param email    the email
     * @param password the password
     * @return the customer
     */
    public Customer login(String email, String password) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email) && customer.getPassword().equals(password)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Add item.
     *
     * @param item the item
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * Remove item.
     *
     * @param item the item
     */
    public void removeItem(Item item) {
        items.remove(item);
    }

    /**
     * Add brand.
     *
     * @param brand the brand
     */
    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    /**
     * Remove brand.
     *
     * @param brand the brand
     */
    public void removeBrand(Brand brand) {
        brands.remove(brand);
    }

    /**
     * Add category.
     *
     * @param category the category
     */
    public void addCategory(Category category) {
        categories.add(category);
    }

    /**
     * Remove category.
     *
     * @param category the category
     */
    public void removeCategory(Category category) {
        categories.remove(category);
    }

    /**
     * Place order.
     *
     * @param id              the id
     * @param customer        the customer
     * @param items           the items
     * @param paymentMethod   the payment method
     * @param shippingAddress the shipping address
     */
    public void placeOrder(int id, Customer customer, List<OrderItem> items, PaymentMethod paymentMethod,
                           Address shippingAddress) {
        Order order = new Order(id,customer, items, paymentMethod,shippingAddress);
        orders.add(order);
        customer.addOrder(order);
    }

    /**
     * Calculate total revenue double.
     *
     * @return the double
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Order order : orders) {
            totalRevenue += order.getTotalPrice();
        }
        return totalRevenue;
    }

    /**
     * Calculate total items sold int.
     *
     * @return the int
     */
    public int calculateTotalItemsSold() {
        int totalItemsSold = 0;
        for (Order order : orders) {
            for (OrderItem orderItem : order.getOrderItems()) {
                totalItemsSold += orderItem.getQuantity();
            }
        }
        return totalItemsSold;
    }

    /**
     * Calculate total orders int.
     *
     * @return the int
     */
    public int calculateTotalOrders() {
        return orders.size();
    }

}
