import java.util.ArrayList;
import java.util.List;



public class Catalog {
    private List<Category> categories;
    private List<Brand> brands;
    private List<Item> items;

    public Catalog() {
        categories = new ArrayList<>();
        brands = new ArrayList<>();
        items = new ArrayList<>();
    }

    public void addCategory(Category category) {
        categories.add(category);
    }

    public void removeCategory(Category category) {
        categories.remove(category);
    }

    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    public void removeBrand(Brand brand) {
        brands.remove(brand);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public List<Brand> getBrands() {
        return brands;
    }

    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }
}