import java.util.List;

/**
 * The type Statistics.
 */
public class Statistics {
    /**
     * Calculate total revenue double.
     *
     * @param orders the orders
     * @return the double
     */
    public static double calculateTotalRevenue(List<Order> orders) {
        double totalRevenue = 0.0;
        for (Order order : orders) {
            totalRevenue += order.getTotalPrice();
        }
        return totalRevenue;
    }

    /**
     * Count orders by customer int.
     *
     * @param customer the customer
     * @param orders   the orders
     * @return the int
     */
    public static int countOrdersByCustomer(Customer customer, List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getCustomer().equals(customer)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate average order value double.
     *
     * @param orders the orders
     * @return the double
     */
    public static double calculateAverageOrderValue(List<Order> orders) {
        if (orders.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = calculateTotalRevenue(orders);
        return totalRevenue / orders.size();
    }

    /**
     * Count items sold int.
     *
     * @param item   the item
     * @param orders the orders
     * @return the int
     */
    public static int countItemsSold(Item item, List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            for (OrderItem orderItem : order.getOrderItems()) {
                if (orderItem.getItem().equals(item)) {
                    count += orderItem.getQuantity();
                }
            }
        }
        return count;
    }
}

