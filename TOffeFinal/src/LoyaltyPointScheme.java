public class LoyaltyPointScheme {
    private double earningRate;
    private double redemptionRate;

    public LoyaltyPointScheme(double earningRate, double redemptionRate) {
        this.earningRate = earningRate;
        this.redemptionRate = redemptionRate;
    }

    public double getEarningRate() {
        return earningRate;
    }

    public void setEarningRate(double earningRate) {
        this.earningRate = earningRate;
    }

    public double getRedemptionRate() {
        return redemptionRate;
    }

    public void setRedemptionRate(double redemptionRate) {
        this.redemptionRate = redemptionRate;
    }
}