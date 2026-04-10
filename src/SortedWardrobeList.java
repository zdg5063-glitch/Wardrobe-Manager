import java.util.LinkedList; //linked list import

public class SortedWardrobeList {

    private LinkedList<ClothingItem> list;

    public SortedWardrobeList() {
        list = new LinkedList<>();

        System.out.println("LinkedList items sorted by price (ascending)");

        buildTestData();
        printList();

        System.out.println("=====================================\n");
    }


    //test items (8)
    private void buildTestData() {
        addItem(new BasicClothingItem("T-Shirt", "Shirts", "White", "Nike", 20, 1, "M", "Regular", "Cotton", 5, "Summer"));
        addItem(new BasicClothingItem("Shorts", "Pants", "Blue", "Adidas", 25, 2, "M", "Slim", "Polyester", 3, "Summer"));
        addItem(new BasicClothingItem("Hoodie", "Outerwear", "Black", "Nike", 40, 3, "L", "Loose", "Fleece", 7, "Fall"));
        addItem(new BasicClothingItem("Jeans", "Pants", "Blue", "Levis", 60, 4, "M", "Regular", "Denim", 10, "All"));
        addItem(new BasicClothingItem("Jacket", "Outerwear", "Green", "NorthFace", 80, 5, "L", "Regular", "Nylon", 4, "Winter"));
        addItem(new BasicClothingItem("Sneakers", "Shoes", "White", "Nike", 90, 6, "10", "Regular", "Mesh", 8, "All"));
        addItem(new BasicClothingItem("Boots", "Shoes", "Brown", "Timberland", 120, 7, "10", "Regular", "Leather", 6, "Winter"));
        addItem(new BasicClothingItem("Watch", "Accessories", "Black", "Apple", 250, 8, "One", "Regular", "Metal", 15, "All"));
    }


    //ADD item
    public void addItem(ClothingItem newItem) {
        int index = 0;

        while (index < list.size() &&
                list.get(index).getPrice() < newItem.getPrice()) {
            index++;
        }

        list.add(index, newItem);
    }


    //REMOVE item
    public void removeItem(String name) {
        for (ClothingItem item : list) {
            if (item.getName().equalsIgnoreCase(name)) {
                list.remove(item);
                return;
            }
        }
    }


    //GET item
    public ClothingItem getItem(String name) {
        for (ClothingItem item : list) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }


    //PRINT item
    public void printList() {
        for (ClothingItem item : list) {
            System.out.println(item);
        }
    }
}

