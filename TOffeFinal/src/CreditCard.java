/**
 * The type Credit card.
 */
public class CreditCard extends PaymentMethod {
    private String cardNumber;
    private String expirationDate;
    private String securityCode;

    /**
     * Instantiates a new Credit card.
     *
     * @param cardNumber     the card number
     * @param expirationDate the expiration date
     * @param securityCode   the security code
     */
    public CreditCard(String cardNumber, String expirationDate, String securityCode) {
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.securityCode = securityCode;
    }

    /**
     * Gets card number.
     *
     * @return the card number
     */
// Getters and Setters
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets card number.
     *
     * @param cardNumber the card number
     */
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    /**
     * Gets expiration date.
     *
     * @return the expiration date
     */
    public String getExpirationDate() {
        return expirationDate;
    }

    /**
     * Sets expiration date.
     *
     * @param expirationDate the expiration date
     */
    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    /**
     * Gets security code.
     *
     * @return the security code
     */
    public String getSecurityCode() {
        return securityCode;
    }

    /**
     * Sets security code.
     *
     * @param securityCode the security code
     */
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
