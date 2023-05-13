public class CreditCard extends PaymentMethod {
    private String cardNumber;
    private String expirationDate;
    private String securityCode;

    public CreditCard(String cardNumber, String expirationDate, String securityCode) {
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.securityCode = securityCode;
    }

    // Getters and Setters
    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getSecurityCode() {
        return securityCode;
    }

    public void setSecurityCode(String securityCode) {
        this.securityCode = securityCode;
    }

    @Override
    public boolean processPayment(double amount) {
        // Implement the logic to process a credit card payment for the specified amount
        System.out.println("Processing credit card payment...");
        // TODO: Implement the necessary logic to complete the payment
        return true; // Return true if the payment is successful, and false otherwise
    }
}
