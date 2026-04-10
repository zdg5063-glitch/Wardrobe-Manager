public class Top extends ClothingItem {

    private final String sleeveLength;

    public Top(String name,     //Item.java
               String category, //Item.java
               String color,    //Item.java
               String brand,    //Item.java
               double price,    //Item.java
               int itemId,      //Item.java

               String size,     //ClothingItem.java
               String fit,      //ClothingItem.java
               String material, //ClothingItem.java
               int timesWorn,   //ClothingItem.java
               String season,   //ClothingItem.java

               String sleeveLength) { //THIS CLASS

        super(name, category, color, brand, price, itemId, size, fit, material, timesWorn, season);

        this.sleeveLength = sleeveLength;
    }


    @Override
    public void wearItem() {
        System.out.println("Class: TOP. Method: wearItem() -- Wearing a " + getFit() + " fit top with " + sleeveLength + " sleeves.");
    }

    @Override
    public void costPerWear() {
        double cpw = getPrice() / (getTimesWorn() == 0 ? 1 : getTimesWorn());
        System.out.println("Top.costPerWear(): $" + cpw);
    }
}


