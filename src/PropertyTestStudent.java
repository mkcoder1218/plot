import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Property
 */
public class PropertyTestStudent {
    private Property property1, property2, property3;
    private static final double DELTA = 0.0001; // Tolerance for floating point comparisons
    
    @Before
    public void setUp() {
        property1 = new Property("Lakeside", "Columbia", 2500.0, "John Doe");
        property2 = new Property("Downtown", "Silver Spring", 3000.0, "Jane Smith", 2, 3, 4, 5);
        property3 = new Property(); // Default constructor
    }
    
    @Test
    public void testDefaultConstructor() {
        Property p = new Property();
        assertEquals("", p.getPropertyName());
        assertEquals("", p.getCity());
        assertEquals(0.0, p.getRentAmount(), DELTA);
        assertEquals("", p.getOwner());
        
        // Verify the default plot
        assertEquals(0, p.getPlot().getX());
        assertEquals(0, p.getPlot().getY());
        assertEquals(1, p.getPlot().getWidth());
        assertEquals(1, p.getPlot().getDepth());
    }
    
    @Test
    public void testParameterizedConstructor1() {
        Property p = new Property("Sunset", "Baltimore", 1800.0, "Alice Cooper");
        assertEquals("Sunset", p.getPropertyName());
        assertEquals("Baltimore", p.getCity());
        assertEquals(1800.0, p.getRentAmount(), DELTA);
        assertEquals("Alice Cooper", p.getOwner());
        
        // Verify the default plot
        assertEquals(0, p.getPlot().getX());
        assertEquals(0, p.getPlot().getY());
        assertEquals(1, p.getPlot().getWidth());
        assertEquals(1, p.getPlot().getDepth());
    }
    
    @Test
    public void testParameterizedConstructor2() {
        Plot customPlot = new Plot(5, 6, 7, 8);
        Property p = new Property("Lakeview", "Rockville", 2200.0, "Bob Jones", customPlot);
        assertEquals("Lakeview", p.getPropertyName());
        assertEquals("Rockville", p.getCity());
        assertEquals(2200.0, p.getRentAmount(), DELTA);
        assertEquals("Bob Jones", p.getOwner());
        
        // Verify the custom plot
        assertEquals(5, p.getPlot().getX());
        assertEquals(6, p.getPlot().getY());
        assertEquals(7, p.getPlot().getWidth());
        assertEquals(8, p.getPlot().getDepth());
    }
    
    @Test
    public void testParameterizedConstructor3() {
        Property p = new Property("Mountain View", "Frederick", 1950.0, "Charlie Brown", 10, 11, 12, 13);
        assertEquals("Mountain View", p.getPropertyName());
        assertEquals("Frederick", p.getCity());
        assertEquals(1950.0, p.getRentAmount(), DELTA);
        assertEquals("Charlie Brown", p.getOwner());
        
        // Verify the specified plot
        assertEquals(10, p.getPlot().getX());
        assertEquals(11, p.getPlot().getY());
        assertEquals(12, p.getPlot().getWidth());
        assertEquals(13, p.getPlot().getDepth());
    }
    
    @Test
    public void testCopyConstructor() {
        Property original = new Property("Original", "Bethesda", 2800.0, "David Miller", 5, 6, 7, 8);
        Property copy = new Property(original);
        
        assertEquals(original.getPropertyName(), copy.getPropertyName());
        assertEquals(original.getCity(), copy.getCity());
        assertEquals(original.getRentAmount(), copy.getRentAmount(), DELTA);
        assertEquals(original.getOwner(), copy.getOwner());
        
        // Verify the plot is also copied correctly
        assertEquals(original.getPlot().getX(), copy.getPlot().getX());
        assertEquals(original.getPlot().getY(), copy.getPlot().getY());
        assertEquals(original.getPlot().getWidth(), copy.getPlot().getWidth());
        assertEquals(original.getPlot().getDepth(), copy.getPlot().getDepth());
        
        // Verify it's a deep copy by changing the original
        original.setPropertyName("Modified");
        original.getPlot().setX(99);
        assertEquals("Original", copy.getPropertyName());
        assertEquals(5, copy.getPlot().getX());
    }
    
    @Test
    public void testSettersAndGetters() {
        Property p = new Property();
        
        p.setPropertyName("Test Property");
        p.setCity("Test City");
        p.setRentAmount(3500.0);
        p.setOwner("Test Owner");
        Plot testPlot = new Plot(15, 16, 17, 18);
        p.setPlot(testPlot);
        
        assertEquals("Test Property", p.getPropertyName());
        assertEquals("Test City", p.getCity());
        assertEquals(3500.0, p.getRentAmount(), DELTA);
        assertEquals("Test Owner", p.getOwner());
        assertEquals(15, p.getPlot().getX());
        assertEquals(16, p.getPlot().getY());
        assertEquals(17, p.getPlot().getWidth());
        assertEquals(18, p.getPlot().getDepth());
        
        // Verify that changing the original plot doesn't affect the property's plot
        testPlot.setX(99);
        assertEquals(15, p.getPlot().getX());
    }
    
    @Test
    public void testToString() {
        Property p = new Property("Test House", "Test Town", 2100.0, "Test Person");
        assertEquals("Test House,Test Town,Test Person,2100.0", p.toString());
    }
} 