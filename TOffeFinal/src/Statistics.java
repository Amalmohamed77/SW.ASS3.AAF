import java.util.List;

public class Statistics {
    public static double calculateTotalRevenue(List<Order> orders) {
        double totalRevenue = 0.0;
        for (Order order : orders) {
            totalRevenue += order.getTotalPrice();
        }
        return totalRevenue;
    }

    public static int countOrdersByCustomer(Customer customer, List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getCustomer().equals(customer)) {
                count++;
            }
        }
        return count;
    }

    public static double calculateAverageOrderValue(List<Order> orders) {
        if (orders.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = calculateTotalRevenue(orders);
        return totalRevenue / orders.size();
    }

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

