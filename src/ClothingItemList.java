import java.io.*; //needed for reading and writing files
import java.util.ArrayList; //stores clothing items

public class ClothingItemList {

    private static final long serialVersionUID = 1L; //version number for saved data

    private ArrayList<ClothingItem> items = new ArrayList<>();
    private final String fileName = "data/clothingItems.ser"; //serialized file, to data folder

    // Constructor
    public ClothingItemList() {
        readFromFile();

        if (items == null || items.isEmpty()) {
            createTestData(); //creates the default items
            writeToFile();
            readFromFile();
        }
    }

    // READ (load data)
    public void readFromFile() {
        try {
            FileInputStream fis = new FileInputStream(fileName); //opens .ser file
            ObjectInputStream in = new ObjectInputStream(fis);

            items = (ArrayList<ClothingItem>) in.readObject();

            in.close();
            System.out.println("Clothing items loaded.");

        } catch (FileNotFoundException e) {
            System.out.println("No existing file found. Creating new data.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WRITE (save data)
    public void writeToFile() {
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fos);

            out.writeObject(items);

            out.close();
            System.out.println("Clothing items saved.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Create initial 5 items
    public void createTestData() {
        items = new ArrayList<>();

        items.add(new Top("T-Shirt", "Top", "Black", "Nike", 25.0, 1,
                "M", "Regular", "Cotton", 5, "Summer", "Short"));

        items.add(new Bottom("Jeans", "Bottom", "Blue", "Levi's", 60.0, 2,
                "32", "Slim", "Denim", 10, "All", 32, 32, "Slim"));

        items.add(new Footwear("Sneakers", "Footwear", "White", "Adidas", 80.0, 3,
                "10", "Regular", "Leather", 8, "All", 10.0, "Sneakers"));

        items.add(new Outerwear("Jacket", "Outerwear", "Black", "North Face", 120.0, 4,
                "L", "Loose", "Polyester", 3, "Winter", true, "Jacket"));

        items.add(new Top("Hoodie", "Top", "Gray", "Champion", 50.0, 5,
                "L", "Loose", "Fleece", 7, "Fall", "Long"));

        System.out.println("Test data created.");
    }

    // GET item by index
    public ClothingItem get(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }

    // ADD item
    public void add(ClothingItem item) {
        items.add(item);
        writeToFile(); // persistence
    }

    // UPDATE item
    public void update(int index, ClothingItem item) {
        items.set(index, item);
        writeToFile();
    }

    // DELETE item
    public void remove(int index) {
        items.remove(index);
        writeToFile();
    }

    // SIZE
    public int size() {
        return items.size();
    }

    // EMPTY CHECK
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // GET ALL
    public ArrayList<ClothingItem> getItems() {
        return items;
    }
}