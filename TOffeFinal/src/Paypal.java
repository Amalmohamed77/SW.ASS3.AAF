public class Paypal extends PaymentMethod {
    // Fields
    private String email;
    private String password;

    // Constructor
    public Paypal(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Process payment method
    @Override
    public boolean processPayment(double amount) {
        // Implement logic to process a Paypal payment for the specified amount
        System.out.println("Processing Paypal payment...");
        // TODO: Implement the necessary logic to complete the payment
        return true; // Return true if the payment is successful, and false otherwise
    }
}