import java.util.Date;
import java.util.List;


import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;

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

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
        this.totalAmount = calculateTotalAmount();
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Date getDateShipped() {
        return dateShipped;
    }

    public void setDateShipped(Date dateShipped) {
        this.dateShipped = dateShipped;
    }

    public Address getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(Address shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    // Method to calculate the total amount of the order
    public double calculateTotalAmount() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }

    public double getTotalPrice() {
        return this.totalAmount;
    }

    public OrderItem[] getOrderItems() {
        return this.items.toArray(new OrderItem[0]);
    }
}
