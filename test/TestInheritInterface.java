import java.util.ArrayList;

public class TestInheritInterface {

    public static void main(String[] args) {
        testClassHierarchy();
        testInterface();
    }

    private static void testClassHierarchy() {
        System.out.println("Testing Class Hierarchy:");
        System.out.println("------------------------------------------------------------------------------------------");


        ArrayList<ClothingItem> clothingItems = new ArrayList<>();

        //INSTANTIATED SUBCLASSES TOP, BOTTOM, FOOTWEAR, OUTERWEAR


        clothingItems.add(new Top(
                "T-shirt", "Top", "Blue",
                "Goodfellow", 29.99, 101,
                "L", "Slim", "Cotton", 13,
                "Summer", "short"));

        clothingItems.add(new Bottom(
                "Jeans", "Bottom", "Blue", "Old Navy", 35.99,
                201, "L", "Baggy", "Cotton", 34, "Year Round",
                32, 34, "Relaxed"));

        clothingItems.add(new Footwear(
                "Sneakers", "Footwear", "Red", "Nike", 89.99, 301,
                "Normal", "Normal", "Synthetic", 10, "Year Round",
                10.5, "Running"));

        clothingItems.add(new Outerwear(
                "Jacket", "Outerwear", "Black", "Nike", 39.99, 401,
                "L", "Slim", "Synthetic", 5, "Winter",
                true, "Puffer"));

        for (ClothingItem item : clothingItems) {
            item.wearItem();
            item.costPerWear();
            System.out.println("------------------------------------------------------------------------------------------");
        }
    }

    private static void testInterface () {
        System.out.println("Testing Interface Trackable");
        System.out.println("------------------------------------------------------------------------------------------");


        ArrayList<Trackable> trackable = new ArrayList<>();

        //INSTANTIATED SUBCLASSES

        trackable.add(new Top(
                "Tank Top", "Top", "White", "Nike", 19.99, 500,
                "S", "Regular", "Cotton", 4, "Summer",
                "Sleeveless"));

        trackable.add(new Bottom(
                "Shorts", "Bottom", "Black", "Adidas", 24.99, 501,
                "M", "Athletic", "Polyester", 8, "Summer",
                30, 5, "Sport"));


        for (Trackable t : trackable) {
            t.wearItem();
            t.costPerWear();
            System.out.println("------------------------------------------------------------------------------------------");
        }
    }
}


