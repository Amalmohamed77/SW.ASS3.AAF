//

//import com.example.PaymentMethod;

public class PayPal extends PaymentMethod {
    private String email;
    private String password;

    //@Override
    public boolean processPayment(double amount) {
        // Implementation of payment processing logic goes here
        return true; // Return true if payment was successful, false otherwise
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
}
