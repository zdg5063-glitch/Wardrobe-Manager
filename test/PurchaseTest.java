import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PurchaseTest {

    private Purchase purchase;

    @BeforeEach
    void setUp() {
        // Initialize a Purchase object before each test
        purchase = new Purchase(201, 1234, "Levi's Store", "2026-01-15", 59.99);
    }

    @Test
    void testGetPurchaseId() {
        assertEquals(201, purchase.getPurchaseId());
    }

    @Test
    void testSetPurchaseId() {
        purchase.setPurchaseId(202);
        assertEquals(202, purchase.getPurchaseId());
    }

    @Test
    void testGetItemId() {
        assertEquals(1234, purchase.getItemId());
    }

    @Test
    void testSetItemId() {
        purchase.setItemId(4321);
        assertEquals(4321, purchase.getItemId());
    }

    @Test
    void testGetStoreName() {
        assertEquals("Levi's Store", purchase.getStoreName());
    }

    @Test
    void testSetStoreName() {
        purchase.setStoreName("Gap");
        assertEquals("Gap", purchase.getStoreName());
    }

    @Test
    void testGetPurchaseDate() {
        assertEquals("2026-01-15", purchase.getPurchaseDate());
    }

    @Test
    void testSetPurchaseDate() {
        purchase.setPurchaseDate("2026-02-02");
        assertEquals("2026-02-02", purchase.getPurchaseDate());
    }

    @Test
    void testGetPurchasePrice() {
        assertEquals(59.99, purchase.getPurchasePrice());
    }

    @Test
    void testSetPurchasePrice() {
        purchase.setPurchasePrice(75.50);
        assertEquals(75.50, purchase.getPurchasePrice());
    }

    @Test
    void testToString() {
        String actual = purchase.toString();

        // Check that the string contains all important fields
        assertTrue(actual.contains("purchaseId=201"));
        assertTrue(actual.contains("itemId='1234'"));
        assertTrue(actual.contains("storeName='Levi's Store'"));
        assertTrue(actual.contains("purchaseDate='2026-01-15'"));
        assertTrue(actual.contains("purchasePrice=59.99"));
    }
}
