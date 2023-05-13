/**
 * The type Loyalty point scheme.
 */
public class LoyaltyPointScheme {
    private double earningRate;
    private double redemptionRate;

    /**
     * Instantiates a new Loyalty point scheme.
     *
     * @param earningRate    the earning rate
     * @param redemptionRate the redemption rate
     */
    public LoyaltyPointScheme(double earningRate, double redemptionRate) {
        this.earningRate = earningRate;
        this.redemptionRate = redemptionRate;
    }

    /**
     * Gets earning rate.
     *
     * @return the earning rate
     */
    public double getEarningRate() {
        return earningRate;
    }

    /**
     * Sets earning rate.
     *
     * @param earningRate the earning rate
     */
    public void setEarningRate(double earningRate) {
        this.earningRate = earningRate;
    }

    /**
     * Gets redemption rate.
     *
     * @return the redemption rate
     */
    public double getRedemptionRate() {
        return redemptionRate;
    }

    /**
     * Sets redemption rate.
     *
     * @param redemptionRate the redemption rate
     */
    public void setRedemptionRate(double redemptionRate) {
        this.redemptionRate = redemptionRate;
    }
}