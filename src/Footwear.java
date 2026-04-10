public class Footwear extends ClothingItem {

    private final double shoeSize;
    private final String footwearType;

    public Footwear(String name,        //Item.java
                    String category,    //Item.java
                    String color,       //Item.java
                    String brand,       //Item.java
                    double price,       //Item.java
                    int itemId,         //Item.java

                    String size,        //ClothingItem.java
                    String fit,         //ClothingItem.java
                    String material,    //ClothingItem.java
                    int timesWorn,      //ClothingItem.java
                    String season,       //ClothingItem.java

                    double shoeSize,    //THIS FILE
                    String footwearType) { //THIS FILE

        super(name, category, color, brand, price, itemId, //CALLS FROM Item.java
                size, fit, material, timesWorn, season);  // and ClothingItem.java

        this.shoeSize = shoeSize;
        this.footwearType = footwearType;

        }

    @Override
    public void wearItem() {
        System.out.println("Class: FOOTWEAR. Method: wearItem() -- Shoe size: " + shoeSize + ", footwear type: " + footwearType);
    }

    @Override
    public void costPerWear() {
        double cpw = getPrice() / (getTimesWorn() == 0 ? 1 : getTimesWorn());
        System.out.println("Footwear.costPerWear(): $" + cpw);
    }
}

