import java.util.ArrayList;
import java.util.List;
import java.util.*;

/**
 * The type Brand.
 */
public class Brand {
    private String name;
    private List<Item> items;

    /**
     * Instantiates a new Brand.
     *
     * @param name the name
     */
    public Brand(String name) {
        this.name = name;
        this.items = new ArrayList<>();
    }

    /**
     * Gets name.
     *
     * @return the name
     */
// Getters and Setters
    public String getName() {
        return name;
    }

    /**
     * Sets name.
     *
     * @param name the name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public List<Item> getItems() {
        return items;
    }

    /**
     * Sets items.
     *
     * @param items the items
     */
    public void setItems(List<Item> items) {
        this.items = items;
    }
}