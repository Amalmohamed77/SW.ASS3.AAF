/**
 * The type Order item.
 */
public class OrderItem {
    private Item item;
    private int quantity;

    /**
     * Instantiates a new Order item.
     *
     * @param item     the item
     * @param quantity the quantity
     */
    public OrderItem(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    /**
     * Gets item.
     *
     * @return the item
     */
    public Item getItem() {
        return item;
    }

    /**
     * Sets item.
     *
     * @param item the item
     */
    public void setItem(Item item) {
        this.item = item;
    }

    /**
     * Gets quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets quantity.
     *
     * @param quantity the quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets item subtotal.
     *
     * @return the item subtotal
     */
    public double getItemSubtotal() {
        return item.getPrice() * quantity;
    }

    /**
     * Calculate subtotal double.
     *
     * @return the double
     */
    public double calculateSubtotal() {
        return getItemSubtotal();
    }
}