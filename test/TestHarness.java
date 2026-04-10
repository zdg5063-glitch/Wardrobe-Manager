public class TestHarness {
    public TestHarness() {
    }

    public static void main(String[] args) {
        TestHarness th = new TestHarness();
        //MAKE SURE TO CALL THE CLASSES YOU ARE TESTING HERE!!!
        th.testItemClass();
        th.testWardrobeClass();
    }







    //ITEM
    public void testItemClass() {
        System.out.println("Testing the Item class:");

        Item i1 = new Item();

        if (i1 != null) {
            System.out.println(i1.getItemId());
            System.out.println(i1.getPrice());
            System.out.println(i1.getBrand());
            System.out.println(i1.getColor());
            System.out.println(i1.getCategory());
            System.out.println(i1.getName());
        } else {
            System.out.println("There was an error creating the item");
        }

        //test setters
        i1.setItemId(1234);
        i1.setPrice(79.99);
        i1.setBrand("Old Navy");
        i1.setColor("Red");
        i1.setCategory("Pants");
        i1.setName("red pants");

        //tests toString, prints item
        System.out.println(i1.toString());

        // parameterized constructor test
        Item i2 = new Item(
                "T-Shirt",
                "Top",
                "Black",
                "Nike",
                29.99,
                101);
        System.out.println(i2);

    }








    //WARDROBE
    public void testWardrobeClass() {
        System.out.println("Testing the Wardrobe class:");

        Wardrobe w1 = new Wardrobe();

        if (w1 != null) {
            System.out.println(w1.getWardrobeId());
            System.out.println(w1.getTotalItems());
            System.out.println(w1.getOwnerName());
            System.out.println(w1.getSeasonFocus());
            System.out.println(w1.getTotalValue());
        }

        else {
            System.out.println("There was an error creating the wardrobe");
        }

        // test setters
        w1.setWardrobeId(123);
        w1.setTotalItems(15);
        w1.setOwnerName("Zachary");
        w1.setSeasonFocus("Spring");
        w1.setTotalValue(534.71);

        // test toString, prints wardrobe
        System.out.println(w1.toString());

        // parameterized constructor test
        Wardrobe w2 = new Wardrobe(1, 42, "Zach", "Fall", 1250.75);
        System.out.println(w2);
    }
}

