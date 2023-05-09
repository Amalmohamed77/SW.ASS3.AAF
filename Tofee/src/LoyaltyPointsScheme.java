public class LoyaltyPointsScheme {
    private double earningRate;
    private double redemptionRate;

    public LoyaltyPointsScheme(double earningRate, double redemptionRate) {
        this.earningRate = earningRate;
        this.redemptionRate = redemptionRate;
    }

    // Getters and Setters
    public void setEarningRate(double rate) {
        this.earningRate = rate;
    }

    public void setRedemptionRate(double rate) {
        this.redemptionRate = rate;
    }

    public double getEarningRate() {
        return earningRate;
    }

    public double getRedemptionRate() {
        return redemptionRate;
    }
}
