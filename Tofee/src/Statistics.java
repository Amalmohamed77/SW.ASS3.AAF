public class Statistics {
    private double salesRevenue;
    private int numberOfOrders;

    public Statistics(double salesRevenue, int numberOfOrders) {
        this.salesRevenue = salesRevenue;
        this.numberOfOrders = numberOfOrders;
    }

    // Getters and Setters
    public double getSalesRevenue() {
        return salesRevenue;
    }

    public void setSalesRevenue(double salesRevenue) {
        this.salesRevenue = salesRevenue;
    }

    public int getNumberOfOrders() {
        return numberOfOrders;
    }

    public void setNumberOfOrders(int numberOfOrders) {
        this.numberOfOrders = numberOfOrders;
    }
}
