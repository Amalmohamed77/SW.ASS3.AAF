import java.util.Date;
import java.util.List;


import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;

/**
 * The type Order.
 */
public class Order {
    private int id;
    private Customer customer;
    private List<OrderItem> items;
    private PaymentMethod paymentMethod;
    private double totalAmount;
    private boolean isPaid;
    private Date dateCreated;
    private Date dateShipped;
    private Address shippingAddress;

    /**
     * Instantiates a new Order.
     *
     * @param id              the id
     * @param customer        the customer
     * @param items           the items
     * @param paymentMethod   the payment method
     * @param shippingAddress the shipping address
     */
    public Order(int id, Customer customer, List<OrderItem> items, PaymentMethod paymentMethod,
                 Address shippingAddress) {
        this.id = id;
        this.customer = customer;
        this.items = items;
        this.paymentMethod = paymentMethod;
        this.shippingAddress = shippingAddress;
        this.totalAmount = calculateTotalAmount();
        this.isPaid = false;
        this.dateCreated = new Date();
        this.dateShipped = null;
    }

//    public Order(Customer customer, List<OrderItem> orderItems, PaymentMethod paymentMethod) {
//    }

    /**
     * Gets id.
     *
     * @return the id
     */
// Getters and setters
    public int getId() {
        return id;
    }

    /**
     * Sets id.
     *
     * @param id the id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets customer.
     *
     * @return the customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets customer.
     *
     * @param customer the customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * Sets items.
     *
     * @param items the items
     */
    public void setItems(List<OrderItem> items) {
        this.items = items;
        this.totalAmount = calculateTotalAmount();
    }

    /**
     * Gets payment method.
     *
     * @return the payment method
     */
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Sets payment method.
     *
     * @param paymentMethod the payment method
     */
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    /**
     * Gets total amount.
     *
     * @return the total amount
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Is paid boolean.
     *
     * @return the boolean
     */
    public boolean isPaid() {
        return isPaid;
    }

    /**
     * Sets paid.
     *
     * @param paid the paid
     */
    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    /**
     * Gets date created.
     *
     * @return the date created
     */
    public Date getDateCreated() {
        return dateCreated;
    }

    /**
     * Sets date created.
     *
     * @param dateCreated the date created
     */
    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    /**
     * Gets date shipped.
     *
     * @return the date shipped
     */
    public Date getDateShipped() {
        return dateShipped;
    }

    /**
     * Sets date shipped.
     *
     * @param dateShipped the date shipped
     */
    public void setDateShipped(Date dateShipped) {
        this.dateShipped = dateShipped;
    }

    /**
     * Gets shipping address.
     *
     * @return the shipping address
     */
    public Address getShippingAddress() {
        return shippingAddress;
    }

    /**
     * Sets shipping address.
     *
     * @param shippingAddress the shipping address
     */
    public void setShippingAddress(Address shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    /**
     * Calculate total amount double.
     *
     * @return the double
     */
// Method to calculate the total amount of the order
    public double calculateTotalAmount() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }

    /**
     * Gets total price.
     *
     * @return the total price
     */
    public double getTotalPrice() {
        return this.totalAmount;
    }

    /**
     * Get order items order item [ ].
     *
     * @return the order item [ ]
     */
    public OrderItem[] getOrderItems() {
        return this.items.toArray(new OrderItem[0]);
    }
}
