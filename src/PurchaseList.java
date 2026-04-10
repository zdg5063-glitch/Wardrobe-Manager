import java.io.*;
import java.util.ArrayList;

public class PurchaseList {

    private static final long serialVersionUID = 1L;

    private ArrayList<Purchase> purchases = new ArrayList<>();
    private final String fileName = "data/purchases.ser";

    public PurchaseList() {
        readFromFile();

        if (purchases == null || purchases.isEmpty()) {
            createTestData();
            writeToFile();
            readFromFile();
        }
    }

    public void readFromFile() {
        try {
            FileInputStream fis = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(fis);

            purchases = (ArrayList<Purchase>) in.readObject();

            in.close();
            System.out.println("Purchases loaded.");

        } catch (FileNotFoundException e) {
            System.out.println("No purchase file found. Creating new data.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeToFile() {
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fos);

            out.writeObject(purchases);

            out.close();
            System.out.println("Purchases saved.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createTestData() {
        purchases = new ArrayList<>();

        purchases.add(new Purchase(1, 1, "Nike Store", "2024-01-10", 25.0));
        purchases.add(new Purchase(2, 2, "Levi's", "2024-02-15", 60.0));
        purchases.add(new Purchase(3, 3, "Adidas", "2024-03-20", 80.0));
        purchases.add(new Purchase(4, 4, "North Face", "2024-04-05", 120.0));
        purchases.add(new Purchase(5, 5, "Champion", "2024-05-12", 50.0));

        System.out.println("Purchase test data created.");
    }

    public void add(Purchase purchase) {
        purchases.add(purchase);
        writeToFile();
    }

    public void remove(int index) {
        purchases.remove(index);
        writeToFile();
    }

    public ArrayList<Purchase> getPurchases() {
        return purchases;
    }
}