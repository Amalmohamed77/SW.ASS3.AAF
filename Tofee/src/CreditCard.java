//public class CreditCard {
//}

public class CreditCard extends PaymentMethod {
    private String cardNumber;
    private String expiryDate;
    private String cvv;

    @Override
    public boolean processPayment(double amount) {
        // Implementation of payment processing logic goes here
        return true; // Return true if payment was successful, false otherwise
    }

    // Getters and Setters
    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
}