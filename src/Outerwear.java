public class Outerwear extends ClothingItem {

    private boolean waterproof;
    private String insulationType;

    public Outerwear(String name,       //Item.java
                      String category,  //Item.java
                      String color,     //Item.java
                      String brand,     //Item.java
                      double price,     //Item.java
                      int itemId,       //Item.java

                      String size,      //ClothingItem.java
                      String fit,       //ClothingItem.java
                      String material,  //ClothingItem.java
                      int timesWorn,    //ClothingItem.java
                      String season,    //ClothingItem.java

                      boolean waterproof, //THIS FILE
                      String insulationType) { //THIS FILE

        super(name, category, color, brand, price, itemId, //CALLS FROM Item.java
                size, fit, material, timesWorn, season);  // and ClothingItem.java

        this.waterproof = waterproof;
        this.insulationType = insulationType;

    }

    @Override
    public void wearItem() {
        System.out.println("Class: OUTERWEAR. Method: wearItem() -- waterproof: " + waterproof + ". insulation type: " + insulationType);
    }

    @Override
    public void costPerWear() {
        double cpw = getPrice() / (getTimesWorn() == 0 ? 1 : getTimesWorn());
        System.out.println("Outerwear.costPerWear(): $" + cpw);
    }
}

