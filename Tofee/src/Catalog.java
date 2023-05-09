//public class Catalog {
//}

import java.util.*;

public class Catalog {
    // The catalogItems map holds the items in the catalog, grouped by category and brand
    private Map<Category, Map<Brand, List<Item>>> catalogItems;

    // The onlineStore field holds a reference to the online store that owns this catalog
    private OnlineStore onlineStore;

    public Catalog(OnlineStore onlineStore) {
        this.catalogItems = new HashMap<>();
        this.onlineStore = onlineStore;
    }

    public void addCategory(Category category) {
        // TODO: Implement the logic to add a new category to the catalogItems map
    }

    public void removeCategory(Category category) {
        // TODO: Implement the logic to remove a category from the catalogItems map
    }

    public void addBrand(Brand brand) {
        // TODO: Implement the logic to add a new brand to the catalogItems map
    }

    public void removeBrand(Brand brand) {
        // TODO: Implement the logic to remove a brand from the catalogItems map
    }

    public void addItem(Item item, Category category, Brand brand) {
        // TODO: Implement the logic to add a new item to the catalogItems map, under the specified category and brand
    }

    public void removeItem(Item item, Category category, Brand brand) {
        // TODO: Implement the logic to remove an item from the catalogItems map, under the specified category and brand
    }

    public List<Item> searchItems(String keyword) {
        // TODO: Implement the logic to search the catalogItems map for items that match the given keyword, and return a list of matching items
        return null;
    }

    public List<Item> filterItemsByCategory(Category category) {
        // TODO: Implement the logic to filter the catalogItems map by the specified category, and return a list of matching items
        return null;
    }

    public List<Item> filterItemsByBrand(Brand brand) {
        // TODO: Implement the logic to filter the catalogItems map by the specified brand, and return a list of matching items
        return null;
    }

    public Map<Category, Map<Brand, List<Item>>> getCatalogItems() {
        // This method returns the entire catalogItems map
        return this.catalogItems;
    }
}
