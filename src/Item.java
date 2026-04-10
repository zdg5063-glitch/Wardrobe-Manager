import java.io.Serializable;

public class Item implements Serializable {

    private String name;
    private String category;
    private String color;
    private String brand;
    private Double price;
    private Integer itemId;

    // Parameterized constructor
    public Item(String name, String category, String color, String brand, Double price, Integer itemId) {
        this.name = name;
        this.category = category;
        this.color = color;
        this.brand = brand;
        this.price = price;
        this.itemId = itemId;
    }

    //default constructor for the TestHarness
    public Item() {
    }

    // Accessors and mutators (getters and setters)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    @Override
    public String toString() {
        return String.format(
                "Item{name='%s', category='%s', color='%s', brand='%s', price=%.2f, itemId=%d}",
                name, category, color, brand, price, itemId
        );
    }
}

