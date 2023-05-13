import java.util.*;

/**
 * The type Main.
 */
public class Main {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();
        Scanner scanner = new Scanner(System.in);
        Customer customer=null;


        while (true) {
            // Display menu options
            System.out.println("Select an option:");
            System.out.println("1. Register a new customer");
            System.out.println("2. Login as a customer");
            System.out.println("3. Add an item to the store");
            System.out.println("4. Remove an item from the store");
            System.out.println("5. Add a brand to the store");
            System.out.println("6. Remove a brand from the store");
            System.out.println("7. Add a category to the store");
            System.out.println("8. Remove a category from the store");
            System.out.println("9. Place an order");
            System.out.println("10. Calculate total revenue");
            System.out.println("11. Calculate total orders");
            System.out.println("12. Calculate total items sold");
            System.out.println("13. Exit");

            int option = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (option) {
                case 1:
                    // Register a new customer
                    boolean isRegistered = false;
                    System.out.println("Enter the username:");
                    String username = scanner.nextLine();
                    System.out.println("Enter the password:");
                    String password = scanner.nextLine();
                    System.out.println("Enter the first name:");
                    String firstName = scanner.nextLine();
                    System.out.println("Enter the last name:");
                    String lastName = scanner.nextLine();
                    System.out.println("Enter the street address:");
                    String street = scanner.nextLine();
                    System.out.println("Enter the city:");
                    String city = scanner.nextLine();
                    System.out.println("Enter the state:");
                    String state = scanner.nextLine();
                    System.out.println("Enter the ZIP code:");
                    String zipCode = scanner.nextLine();
                    Address address = new Address(street, city, state, zipCode);
                    System.out.println("Enter the email address:");
                    String email = scanner.nextLine();
                    System.out.println("Enter the phone number:");
                    String phone = scanner.nextLine();

                    customer= store.registerCustomer(username, password, firstName, lastName, address, email, phone);

                    if (customer != null) {
                        customer.register();
//                        System.out.println("OTP has been sent to user's email.");
                        System.out.print("Enter OTP received on email: ");
                        String otp = scanner.nextLine();
                        boolean isOTPVerified = customer.verifyOTP(otp);
                        if (!isOTPVerified) {
                            System.out.println("OTP verification failed.");
                            break;
                        }

                        System.out.println("Customer registered successfully.");
                        // Set isRegistered to true
                        isRegistered = true;
                    }

                    else {
                        System.out.println("Failed to register customer.");
                    }
                    break;





//                    if (customer != null) {
//                        isRegistered = customer.register();
//                        if (isRegistered) {
//                            System.out.println("OTP has been sent to user's email.");
//                        } else {
//                            System.out.println("Failed to send OTP to user's email.");
//                            return;
//                        }
//                        //Scanner scanner = new Scanner(System.in);
//                        System.out.print("Enter OTP received on email: ");
//                        String otp = scanner.nextLine();
//                        boolean isOTPVerified = customer.verifyOTP(otp);
//                        if (!isOTPVerified) {
//                            System.out.println("OTP verification failed.");
//                            return;
//                        }
//                    }
//                    else {
//                        System.out.println("You cant register a new customer.");
//                    }
//
//                    if (isRegistered) {
//                        store.registerCustomer(username, password, firstName, lastName, address, email, phone);
//                        System.out.println("Customer registered successfully.");
//                    }
//                    break;

//                    if(customer!=null)
//                    {
//                        boolean isRegistered = customer.register();
//
//                    }
//
//
//                    if (isRegistered) {
//                        System.out.println("OTP has been sent to user's email.");
//                    } else {
//                        System.out.println("Failed to send OTP to user's email.");
//                        return;
//                    }
//                    //Scanner scanner = new Scanner(System.in);
//                    System.out.print("Enter OTP received on email: ");
//                    String otp = scanner.nextLine();
//                    boolean isOTPVerified = customer.verifyOTP(otp);
//                    if (!isOTPVerified) {
//                        System.out.println("OTP verification failed.");
//                        return;
//                    }
//
//
//
//
//                    store.registerCustomer(username, password, firstName, lastName, address, email, phone);
//                    System.out.println("Customer registered successfully.");
//                    break;
                case 2:
                    // Login as a customer
                    System.out.println("Enter the email address:");
                    String loginEmail = scanner.nextLine();
                    System.out.println("Enter the password:");
                    String loginPassword = scanner.nextLine();
                    customer = store.login(loginEmail, loginPassword);

//                    for (Customer customer : customers) {
//                        if (customer.getEmail().equals(email) && customer.getPassword().equals(password)) {
//
//                            // Send OTP to user's email
//                            User user = customer.getUser();
//                            boolean isOTPSent = user.login();
//                            if (isOTPSent) {
//                                System.out.println("OTP has been sent to user's email.");
//                            } else {
//                                System.out.println("Failed to send OTP to user's email.");
//                                return null;
//                            }
//
//                            // Verify OTP
//                            Scanner scanner = new Scanner(System.in);
//                            System.out.print("Enter OTP received on email: ");
//                            String otp = scanner.nextLine();
//                            boolean isOTPVerified = user.authenticate(otp);
//                            if (!isOTPVerified) {
//                                System.out.println("OTP verification failed.");
//                                return null;
//                            }
//
//                            currentUser = customer;  // set the current user to the logged-in customer
//                            return customer;
//                        }
//                    }
                    if (customer == null) {
                        System.out.println("Invalid email or password.");

                    }

                    else {
                        System.out.println("Login successful.");
                    }
                    break;
                case 3:
                    // Add an item to the store
                    System.out.println("Enter the item ID:");
                    int itemId = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    System.out.println("Enter the item name:");
                    String itemName = scanner.nextLine();
                    System.out.println("Enter the item description:");
                    String itemDescription = scanner.nextLine();
                    System.out.println("Enter the item price:");
                    double itemPrice = scanner.nextDouble();
                    scanner.nextLine(); // Consume the newline character
                    System.out.println("Enter the brand name:");
                    String brandName = scanner.nextLine();
                    Brand brand = new Brand(brandName);
                    System.out.println("Enter the category name:");
                    String categoryName = scanner.nextLine();
                    Category category = new Category(categoryName);
                    Item item = new Item(itemId, itemName, itemDescription, itemPrice, brand, category);
                    store.addItem(item);
                    System.out.println("Item added successfully.");
                    break;
                case 4:
                    // Remove an item from the store
                    System.out.println("Enter the item ID:");
                    itemId = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    Item itemToRemove = null;
                    for (Item i : store.getItems()) {
                        if (i.getId() == itemId) {
                            itemToRemove = i;
                            break;
                        }
                    }
                    if (itemToRemove == null) {
                        System.out.println("Item not found.");
                    } else {
                        store.removeItem(itemToRemove);
                        System.out.println("Item removed successfully.");
                    }
                    break;
                case 5:
                    // Add a brand to the store
                    System.out.println("Enter the brand name:");
                    brandName = scanner.nextLine();
                    brand = new Brand(brandName);
                    store.addBrand(brand);
                    System.out.println("Brand added successfully.");
                    break;
                case 6:
                    // Remove a brand from the store
                    System.out.println("Enter the brand name:");
                    brandName = scanner.nextLine();
                    Brand brandToRemove = null;
                    for (Brand b : store.getBrands()) {
                        if (b.getName().equals(brandName)) {
                            brandToRemove = b;
                            break;
                        }
                    }
                    if (brandToRemove == null) {
                        System.out.println("Brand not found.");
                    } else {
                        store.removeBrand(brandToRemove);
                        System.out.println("Brand removed successfully.");
                    }
                    break;
                case 7:
                    // Add a category to the store
                    System.out.println("Enter the category name:");
                    categoryName = scanner.nextLine();
                    category = new Category(categoryName);
                    store.addCategory(category);
                    System.out.println("Category added successfully.");
                    break;
                case 8:
                    // Remove a category from the store
                    System.out.println("Enter the category name:");
                    categoryName = scanner.nextLine();
                    Category categoryToRemove = null;
                    for (Category c : store.getCategories()) {
                        if (c.getName().equals(categoryName)) {
                            categoryToRemove = c;
                            break;
                        }
                    }
                    if (categoryToRemove == null) {
                        System.out.println("Category not found.");
                    } else {
                        store.removeCategory(categoryToRemove);
                        System.out.println("Category removed successfully.");
                    }
                    break;
                case 9:

                    if (customer == null) {
                        System.out.println("You must be logged in to place an order.");
                        break;
                    }
                    System.out.println("Enter the order ID:");
                    int orderId = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    List<OrderItem> orderItems = new ArrayList<>();
                    while (true) {
                        System.out.println("Enter the item ID (0 to finish):");
                        itemId = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline character
                        if (itemId == 0) {
                            break;
                        }
                        Item orderedItem = null;
                        for (Item i : store.getItems()) {
                            if (i.getId() == itemId) {
                                orderedItem = i;
                                break;
                            }
                        }
                        if (orderedItem == null) {
                            System.out.println("Item not found.");
                            continue;
                        }
                        System.out.println("Enter the quantity:");
                        int quantity = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline character
                        OrderItem orderItem = new OrderItem(orderedItem, quantity);
                        orderItems.add(orderItem);
                    }
                    System.out.println("Select a payment method:");
                    System.out.println("1. Credit card");
                    System.out.println("2. PayPal");
                    int paymentOption = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    PaymentMethod paymentMethod;
                    if (paymentOption == 1) {
                        System.out.println("Enter the credit card number:");
                        String cardNumber = scanner.nextLine();
                        System.out.println("Enter the expiration date (MM/YY):");
                        String expirationDate = scanner.nextLine();
                        System.out.println("Enter the security code:");
                        String securityCode = scanner.nextLine();
                        paymentMethod = new CreditCard(cardNumber, expirationDate, securityCode);
                    } else {
                        System.out.println("Enter the PayPal email address:");
                        email = scanner.nextLine();
                        System.out.println("Enter the PayPal password:");
                        password = scanner.nextLine();
                        paymentMethod = new Paypal(email, password);
                    }
                    System.out.println("Enter the shipping address:");
                    System.out.println("Street:");
                    street = scanner.nextLine();
                    System.out.println("City:");
                    city = scanner.nextLine();
                    System.out.println("State:");
                    state = scanner.nextLine();
                    System.out.println("ZIP code:");
                    zipCode = scanner.nextLine();
                    Address shippingAddress = new Address(street, city, state, zipCode);
                    store.placeOrder(orderId, customer, orderItems, paymentMethod, shippingAddress);
                    System.out.println("Order placed successfully.");
                    break;
                case 10:
                    // Calculate total revenue
                    double totalRevenue = store.calculateTotalRevenue();
                    System.out.println("Total revenue: $" + totalRevenue);
                    break;
                case 11:
                    // Calculate total orders
                    int totalOrders = store.calculateTotalOrders();
                    System.out.println("Total orders: " + totalOrders);
                    break;
                case 12:
                    // Calculate total items sold
                    int totalItemsSold = store.calculateTotalItemsSold();
                    System.out.println("Total items sold: " + totalItemsSold);
                    break;
                case 13:
                    // Exit
                    System.exit(0);
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

}


