/**
 * The type Address.
 */
//public class Address {
//}
public class Address {
    private String street;
    private String city;
    private String state;
    private String zip;
    private Order order;
    private String otp; // One-Time Password for registration and login

    /**
     * Instantiates a new Address.
     *
     * @param street the street
     * @param city   the city
     * @param state  the state
     * @param zip    the zip
     */
    public Address(String street, String city, String state, String zip) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    /**
     * Gets street.
     *
     * @return the street
     */
// Getters and Setters
    public String getStreet() {
        return street;
    }

    /**
     * Sets street.
     *
     * @param street the street
     */
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Gets city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets city.
     *
     * @param city the city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets state.
     *
     * @return the state
     */
    public String getState() {
        return state;
    }

    /**
     * Sets state.
     *
     * @param state the state
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * Gets zip.
     *
     * @return the zip
     */
    public String getZip() {
        return zip;
    }

    /**
     * Sets zip.
     *
     * @param zip the zip
     */
    public void setZip(String zip) {
        this.zip = zip;
    }

    /**
     * Gets order.
     *
     * @return the order
     */
    public Order getOrder() {
        return order;
    }

    /**
     * Sets order.
     *
     * @param order the order
     */
    public void setOrder(Order order) {
        this.order = order;
    }

    /**
     * Gets otp.
     *
     * @return the otp
     */
    public String getOtp() {
        return otp;
    }

    /**
     * Sets otp.
     *
     * @param otp the otp
     */
    public void setOtp(String otp) {
        this.otp = otp;
    }
}