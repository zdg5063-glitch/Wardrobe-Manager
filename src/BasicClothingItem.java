public class BasicClothingItem extends ClothingItem {

    public BasicClothingItem(String name,
                             String category,
                             String color,
                             String brand,
                             double price,
                             int itemId,
                             String size,
                             String fit,
                             String material,
                             int timesWorn,
                             String season
    )

    { //parent class ClothingItem.java
        super(name, category, color, brand, price, itemId,
                size, fit, material, timesWorn, season);
    }

    //Item{name='T-Shirt', category='Shirts', color='White', brand='Nike', price=20.00, itemId=1}
    // | size=M | fit=Regular | material=Cotton | worn=5 | season=Summer
    @Override //overriding toString in Item.java
    public String toString() {
        return super.toString() + String.format( //appending extra details
                " | size=%s | fit=%s | material=%s | worn=%d | season=%s", //% placeholders
                getSize(), getFit(), getMaterial(), getTimesWorn(), getSeason() //fill in the placeholders
        );
    }


    //debugger
    @Override
    public void wearItem() {

    }

    @Override
    public void costPerWear() {

    }
}