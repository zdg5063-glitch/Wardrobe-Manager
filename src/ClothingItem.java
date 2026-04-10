import java.io.Serializable;

public abstract class ClothingItem extends Item implements Trackable, Serializable {
    private String size;
    private String fit;
    private String material;
    private Integer timesWorn;
    private String season;

    public ClothingItem(String name,        //Item.java
                        String category,     //Item.java
                        String color,       //Item.java
                        String brand,       //Item.java
                        double price,       //Item.java
                        int itemId,         //Item.java

                        String size, //this class
                        String fit, //this class
                        String material, //this class
                        int timesWorn, //this class
                        String season) {//this class

        super(name, category, color, brand, price, itemId);

        this.size = size;
        this.fit = fit;
        this.material = material;
        this.timesWorn = timesWorn;
        this.season = season;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFit() {
        return fit;
    }

    public void setFit(String fit) {
        this.fit = fit;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public Integer getTimesWorn() {
        return timesWorn;
    }

    public void setTimesWorn(Integer timesWorn) {
        this.timesWorn = timesWorn;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }
    public String getCategory() {
        return super.getCategory();
    }
}
