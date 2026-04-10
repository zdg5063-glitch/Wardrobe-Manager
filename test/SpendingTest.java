import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SpendingTest {

    private Spending spending;

    @BeforeEach
    void setUp() {
        // Initialize a Spending object before each test
        spending = new Spending(401, 500.00, 50.00, "Tops", "January 2026");
    }

    @Test
    void testGetSpendingId() {
        assertEquals(401, spending.getSpendingId());
    }

    @Test
    void testSetSpendingId() {
        spending.setSpendingId(402);
        assertEquals(402, spending.getSpendingId());
    }

    @Test
    void testGetTotalSpent() {
        assertEquals(500.00, spending.getTotalSpent());
    }

    @Test
    void testSetTotalSpent() {
        spending.setTotalSpent(600.50);
        assertEquals(600.50, spending.getTotalSpent());
    }

    @Test
    void testGetAverageItemCost() {
        assertEquals(50.00, spending.getAverageItemCost());
    }

    @Test
    void testSetAverageItemCost() {
        spending.setAverageItemCost(55.25);
        assertEquals(55.25, spending.getAverageItemCost());
    }

    @Test
    void testGetHighestCategory() {
        assertEquals("Tops", spending.getHighestCategory());
    }

    @Test
    void testSetHighestCategory() {
        spending.setHighestCategory("Bottoms");
        assertEquals("Bottoms", spending.getHighestCategory());
    }

    @Test
    void testGetTrackingPeriod() {
        assertEquals("January 2026", spending.getTrackingPeriod());
    }

    @Test
    void testSetTrackingPeriod() {
        spending.setTrackingPeriod("February 2026");
        assertEquals("February 2026", spending.getTrackingPeriod());
    }

    @Test
    void testToString() {
        String actual = spending.toString();

        // Check that the string contains all important fields
        assertTrue(actual.contains("spendingId=401"));
        assertTrue(actual.contains("totalSpent=500.0"));
        assertTrue(actual.contains("averageItemCost=50.0"));
        assertTrue(actual.contains("highestSpendingCategory='Tops'"));
        assertTrue(actual.contains("trackingPeriod='January 2026'"));
    }
}

