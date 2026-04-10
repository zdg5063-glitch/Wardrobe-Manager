public class Main {
    public static void main(String[] args) {
        new ClothingItemController();

        SortedWardrobeList wardrobe = new SortedWardrobeList();

        // ADD (middle)
        System.out.println("Adding Item: Blazer ($70)");
        wardrobe.printList();

        wardrobe.addItem(new BasicClothingItem("Blazer", "Outerwear", "Gray", "Zara", 70, 9,
                "M", "Slim", "Cotton", 2, "Fall"));

        System.out.println("After Adding:");
        wardrobe.printList();
        System.out.println("-----------");

        // REMOVE (middle)
        System.out.println("Removing Item: Jeans");
        wardrobe.printList();

        wardrobe.removeItem("Jeans");

        System.out.println("After Removing:");
        wardrobe.printList();
        System.out.println("-----------");

        // GET
        System.out.println("Getting Item: Hoodie");
        ClothingItem found = wardrobe.getItem("Hoodie");

        if (found != null) {
            System.out.println("Found: " + found);
        }

        System.out.println("-----------");
        wardrobe.printList();
    }
}
