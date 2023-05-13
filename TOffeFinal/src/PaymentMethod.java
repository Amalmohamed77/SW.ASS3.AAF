/**
 * The type Payment method.
 */
public abstract class PaymentMethod {
    /**
     * Process payment boolean.
     *
     * @param amount the amount
     * @return the boolean
     */
    public abstract boolean processPayment(double amount);
}




