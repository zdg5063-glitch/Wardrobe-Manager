public class Bottom extends ClothingItem {

    private final int waistSize;
    private final int inseam;
    private final String style;

    public Bottom(String name,      //Item.java
                  String category,  //Item.java
                  String color,     //Item.java
                  String brand,     //Item.java
                  double price,     //Item.java
                  int itemId,       //Item.java

                  String size,      //ClothingItem.java
                  String fit,       //ClothingItem.java
                  String material, //ClothingItem.java
                  int timesWorn,    //ClothingItem.java
                  String season,    //ClothingItem.java

                  int waistSize,    //THIS FILE
                  int inseam,       //THIS FILE
                  String style) {   //THIS FILE

        super(name, category, color, brand, price, itemId, //CALLS FROM Item.java
                size, fit, material, timesWorn, season);  // and ClothingItem.java

        this.waistSize = waistSize;
        this.inseam = inseam;
        this.style = style;
    }

    @Override
    public void wearItem() {
        System.out.println("Class: BOTTOM.  Method: wearItem() -- Waist: " + waistSize + ", Inseam: " + inseam + ", Style: " + style);
    }

    @Override
    public void costPerWear() {
        double cpw = getPrice() / (getTimesWorn() == 0 ? 1 : getTimesWorn());
        System.out.println("Bottom.costPerWear(): $" + cpw);
    }
}
