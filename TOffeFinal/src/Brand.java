import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Brand {
    private String name;
    private List<Item> items;

    public Brand(String name) {
        this.name = name;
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
}