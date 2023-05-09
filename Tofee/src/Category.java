import java.util.*;

public class Category {
    private String name;
    private List<Item> items;
    private Catalog catalog;

    public Category(String name, Catalog catalog) {
        this.name = name;
        this.catalog = catalog;
        this.items = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public Catalog getCatalog() {
        return catalog;
    }

    public void setCatalog(Catalog catalog) {
        this.catalog = catalog;
    }
}
