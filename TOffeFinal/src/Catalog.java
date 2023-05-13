import java.util.ArrayList;
import java.util.List;


/**
 * The type Catalog.
 */
public class Catalog {
    private List<Category> categories;
    private List<Brand> brands;
    private List<Item> items;

    /**
     * Instantiates a new Catalog.
     */
    public Catalog() {
        categories = new ArrayList<>();
        brands = new ArrayList<>();
        items = new ArrayList<>();
    }

    /**
     * Add category.
     *
     * @param category the category
     */
    public void addCategory(Category category) {
        categories.add(category);
    }

    /**
     * Remove category.
     *
     * @param category the category
     */
    public void removeCategory(Category category) {
        categories.remove(category);
    }

    /**
     * Add brand.
     *
     * @param brand the brand
     */
    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    /**
     * Remove brand.
     *
     * @param brand the brand
     */
    public void removeBrand(Brand brand) {
        brands.remove(brand);
    }

    /**
     * Add item.
     *
     * @param item the item
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * Remove item.
     *
     * @param item the item
     */
    public void removeItem(Item item) {
        items.remove(item);
    }

    /**
     * Gets categories.
     *
     * @return the categories
     */
    public List<Category> getCategories() {
        return categories;
    }

    /**
     * Sets categories.
     *
     * @param categories the categories
     */
    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    /**
     * Gets brands.
     *
     * @return the brands
     */
    public List<Brand> getBrands() {
        return brands;
    }

    /**
     * Sets brands.
     *
     * @param brands the brands
     */
    public void setBrands(List<Brand> brands) {
        this.brands = brands;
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