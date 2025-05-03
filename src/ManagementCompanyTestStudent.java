import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for ManagementCompany
 */
public class ManagementCompanyTestStudent {
    private ManagementCompany mgmtCo1, mgmtCo2, mgmtCo3;
    private Property prop1, prop2, prop3, prop4, prop5, prop6;
    private static final double DELTA = 0.0001; // Tolerance for floating point comparisons
    
    @Before
    public void setUp() {
        // Create management companies
        mgmtCo1 = new ManagementCompany("Railey", "12345", 6.0);
        mgmtCo2 = new ManagementCompany("CMSC203 Property", "54321", 5.0, 5, 5, 2, 2);
        mgmtCo3 = new ManagementCompany(); // Default constructor
        
        // Create properties
        prop1 = new Property("Property 1", "Silver Spring", 2450.00, "John Smith", 1, 1, 2, 2);
        prop2 = new Property("Property 2", "Rockville", 1550.00, "Jane Doe", 5, 1, 2, 2);
        prop3 = new Property("Property 3", "Gaithersburg", 1800.00, "Bob Johnson", 8, 1, 2, 2);
        prop4 = new Property("Property 4", "Bethesda", 3000.00, "Alice Brown", 1, 5, 2, 2);
        prop5 = new Property("Property 5", "College Park", 2100.00, "Charlie Davis", 5, 5, 2, 2);
        prop6 = new Property("Property 6", "Germantown", 1900.00, "David Wilson", 9, 9, 2, 2);
    }
    
    @Test
    public void testDefaultConstructor() {
        ManagementCompany m = new ManagementCompany();
        assertEquals("", m.getName());
        assertEquals("", m.getTaxID());
        assertEquals(0.0, m.getMgmFee(), DELTA);
        assertEquals(0, m.getPropertiesCount());
        
        // Verify the default plot
        assertEquals(0, m.getPlot().getX());
        assertEquals(0, m.getPlot().getY());
        assertEquals(10, m.getPlot().getWidth());
        assertEquals(10, m.getPlot().getDepth());
    }
    
    @Test
    public void testParameterizedConstructor1() {
        ManagementCompany m = new ManagementCompany("Test Company", "12345", 8.0);
        assertEquals("Test Company", m.getName());
        assertEquals("12345", m.getTaxID());
        assertEquals(8.0, m.getMgmFee(), DELTA);
        assertEquals(0, m.getPropertiesCount());
        
        // Verify the default plot
        assertEquals(0, m.getPlot().getX());
        assertEquals(0, m.getPlot().getY());
        assertEquals(10, m.getPlot().getWidth());
        assertEquals(10, m.getPlot().getDepth());
    }
    
    @Test
    public void testParameterizedConstructor2() {
        ManagementCompany m = new ManagementCompany("Another Company", "54321", 9.0, 2, 3, 4, 5);
        assertEquals("Another Company", m.getName());
        assertEquals("54321", m.getTaxID());
        assertEquals(9.0, m.getMgmFee(), DELTA);
        assertEquals(0, m.getPropertiesCount());
        
        // Verify the specified plot
        assertEquals(2, m.getPlot().getX());
        assertEquals(3, m.getPlot().getY());
        assertEquals(4, m.getPlot().getWidth());
        assertEquals(5, m.getPlot().getDepth());
    }
    
    @Test
    public void testCopyConstructor() {
        ManagementCompany original = new ManagementCompany("Original Co", "12345", 7.5, 1, 2, 3, 4);
        // Add a property to original
        original.addProperty(prop1);
        
        ManagementCompany copy = new ManagementCompany(original);
        
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getTaxID(), copy.getTaxID());
        assertEquals(original.getMgmFee(), copy.getMgmFee(), DELTA);
        assertEquals(original.getPropertiesCount(), copy.getPropertiesCount());
        
        // Verify the plot is copied correctly
        assertEquals(original.getPlot().getX(), copy.getPlot().getX());
        assertEquals(original.getPlot().getY(), copy.getPlot().getY());
        assertEquals(original.getPlot().getWidth(), copy.getPlot().getWidth());
        assertEquals(original.getPlot().getDepth(), copy.getPlot().getDepth());
        
        // Verify it's a deep copy by changing the original
        original.setName("Modified");
        original.getPlot().setX(99);
        assertEquals("Original Co", copy.getName());
        assertEquals(1, copy.getPlot().getX());
    }
    
    @Test
    public void testAddProperty1() {
        // Test adding a Property object
        assertEquals(0, mgmtCo1.addProperty(prop1));
        assertEquals(1, mgmtCo1.getPropertiesCount());
        
        // Add more properties
        assertEquals(1, mgmtCo1.addProperty(prop2));
        assertEquals(2, mgmtCo1.addProperty(prop3));
        assertEquals(3, mgmtCo1.getPropertiesCount());
    }
    
    @Test
    public void testAddProperty2() {
        // Test adding a property with name, city, rent, owner
        assertEquals(0, mgmtCo1.addProperty("Test Property", "Test City", 1500.0, "Test Owner"));
        assertEquals(1, mgmtCo1.getPropertiesCount());
        
        // Verify the property was added correctly
        Property addedProp = mgmtCo1.getProperties()[0];
        assertEquals("Test Property", addedProp.getPropertyName());
        assertEquals("Test City", addedProp.getCity());
        assertEquals(1500.0, addedProp.getRentAmount(), DELTA);
        assertEquals("Test Owner", addedProp.getOwner());
    }
    
    @Test
    public void testAddProperty3() {
        // Test adding a property with name, city, rent, owner, x, y, width, depth
        assertEquals(0, mgmtCo1.addProperty("Test Property", "Test City", 1500.0, "Test Owner", 2, 3, 4, 5));
        assertEquals(1, mgmtCo1.getPropertiesCount());
        
        // Verify the property was added correctly
        Property addedProp = mgmtCo1.getProperties()[0];
        assertEquals("Test Property", addedProp.getPropertyName());
        assertEquals("Test City", addedProp.getCity());
        assertEquals(1500.0, addedProp.getRentAmount(), DELTA);
        assertEquals("Test Owner", addedProp.getOwner());
        assertEquals(2, addedProp.getPlot().getX());
        assertEquals(3, addedProp.getPlot().getY());
        assertEquals(4, addedProp.getPlot().getWidth());
        assertEquals(5, addedProp.getPlot().getDepth());
    }
    
    @Test
    public void testAddPropertyWithNull() {
        // Test adding a null property
        assertEquals(-2, mgmtCo1.addProperty((Property)null));
        assertEquals(0, mgmtCo1.getPropertiesCount());
    }
    
    @Test
    public void testAddPropertyNotEncompassed() {
        // Create a property outside the management company's plot
        Property outsideProp = new Property("Outside", "Far Away", 1000.0, "Nobody", 20, 20, 2, 2);
        
        // Try to add it
        assertEquals(-3, mgmtCo1.addProperty(outsideProp));
        assertEquals(0, mgmtCo1.getPropertiesCount());
    }
    
    @Test
    public void testAddPropertyWithOverlap() {
        // Add first property
        assertEquals(0, mgmtCo1.addProperty(prop1));
        
        // Create a property that overlaps with the first one
        Property overlapProp = new Property("Overlap", "Same Place", 1200.0, "Someone", 1, 1, 2, 2);
        
        // Try to add it
        assertEquals(-4, mgmtCo1.addProperty(overlapProp));
        assertEquals(1, mgmtCo1.getPropertiesCount());
    }
    
    @Test
    public void testAddPropertyWhenFull() {
        // Add 5 properties (MAX_PROPERTY is 5)
        mgmtCo1.addProperty(prop1);
        mgmtCo1.addProperty(prop2);
        mgmtCo1.addProperty(prop3);
        mgmtCo1.addProperty(prop4);
        mgmtCo1.addProperty(prop5);
        
        // Try to add a 6th property
        assertEquals(-1, mgmtCo1.addProperty(prop6));
        assertEquals(5, mgmtCo1.getPropertiesCount());
    }
    
    @Test
    public void testRemoveLastProperty() {
        // Add properties
        mgmtCo1.addProperty(prop1);
        mgmtCo1.addProperty(prop2);
        assertEquals(2, mgmtCo1.getPropertiesCount());
        
        // Remove the last property
        mgmtCo1.removeLastProperty();
        assertEquals(1, mgmtCo1.getPropertiesCount());
        assertEquals("Property 1", mgmtCo1.getProperties()[0].getPropertyName());
        assertNull(mgmtCo1.getProperties()[1]);
        
        // Remove another property
        mgmtCo1.removeLastProperty();
        assertEquals(0, mgmtCo1.getPropertiesCount());
        assertNull(mgmtCo1.getProperties()[0]);
    }
    
    @Test
    public void testGetTotalRent() {
        // Add properties with known rent amounts
        mgmtCo1.addProperty(prop1); // 2450.00
        mgmtCo1.addProperty(prop2); // 1550.00
        mgmtCo1.addProperty(prop3); // 1800.00
        
        // Calculate expected total rent
        double expectedTotal = 2450.00 + 1550.00 + 1800.00;
        
        // Test getTotalRent method
        assertEquals(expectedTotal, mgmtCo1.getTotalRent(), DELTA);
    }
    
    @Test
    public void testGetHighestRentProperty() {
        // Add properties with different rent amounts
        mgmtCo1.addProperty(prop1); // 2450.00
        mgmtCo1.addProperty(prop2); // 1550.00
        mgmtCo1.addProperty(prop4); // 3000.00 - highest
        mgmtCo1.addProperty(prop3); // 1800.00
        
        // Get the property with the highest rent
        Property highestRent = mgmtCo1.getHighestRentProperty();
        
        // Verify it's the correct property
        assertEquals("Property 4", highestRent.getPropertyName());
        assertEquals(3000.00, highestRent.getRentAmount(), DELTA);
    }
    
    @Test
    public void testGetHighestRentPropertyWithNoProperties() {
        // No properties added
        assertNull(mgmtCo1.getHighestRentProperty());
    }
    
    @Test
    public void testIsPropertiesFull() {
        // Initially not full
        assertFalse(mgmtCo1.isPropertiesFull());
        
        // Add 5 properties (MAX_PROPERTY is 5)
        mgmtCo1.addProperty(prop1);
        mgmtCo1.addProperty(prop2);
        mgmtCo1.addProperty(prop3);
        mgmtCo1.addProperty(prop4);
        mgmtCo1.addProperty(prop5);
        
        // Now it should be full
        assertTrue(mgmtCo1.isPropertiesFull());
        
        // Remove one property
        mgmtCo1.removeLastProperty();
        
        // Should no longer be full
        assertFalse(mgmtCo1.isPropertiesFull());
    }
    
    @Test
    public void testIsManagementFeeValid() {
        // Valid fees
        ManagementCompany validFee1 = new ManagementCompany("Valid1", "12345", 0.0);
        ManagementCompany validFee2 = new ManagementCompany("Valid2", "12345", 50.0);
        ManagementCompany validFee3 = new ManagementCompany("Valid3", "12345", 100.0);
        
        assertTrue(validFee1.isManagementFeeValid());
        assertTrue(validFee2.isManagementFeeValid());
        assertTrue(validFee3.isManagementFeeValid());
        
        // Invalid fees
        ManagementCompany invalidFee1 = new ManagementCompany("Invalid1", "12345", -1.0);
        ManagementCompany invalidFee2 = new ManagementCompany("Invalid2", "12345", 101.0);
        
        assertFalse(invalidFee1.isManagementFeeValid());
        assertFalse(invalidFee2.isManagementFeeValid());
    }
    
    @Test
    public void testSettersAndGetters() {
        ManagementCompany m = new ManagementCompany();
        
        m.setName("New Name");
        m.setTaxID("New TaxID");
        m.setMgmFee(7.5);
        Plot newPlot = new Plot(3, 4, 5, 6);
        m.setPlot(newPlot);
        
        assertEquals("New Name", m.getName());
        assertEquals("New TaxID", m.getTaxID());
        assertEquals(7.5, m.getMgmFee(), DELTA);
        assertEquals(3, m.getPlot().getX());
        assertEquals(4, m.getPlot().getY());
        assertEquals(5, m.getPlot().getWidth());
        assertEquals(6, m.getPlot().getDepth());
        
        // Check that the plot is copied, not referenced
        newPlot.setX(99);
        assertEquals(3, m.getPlot().getX());
    }
    
    @Test
    public void testToString() {
        // Add properties to a company
        mgmtCo1.addProperty(prop1); // 2450.00
        mgmtCo1.addProperty(prop2); // 1550.00
        
        // Get the string representation
        String result = mgmtCo1.toString();
        
        // Verify it contains essential parts
        assertTrue(result.contains("List of the properties for Railey, taxID: 12345"));
        assertTrue(result.contains("Property 1,Silver Spring,John Smith,2450.0"));
        assertTrue(result.contains("Property 2,Rockville,Jane Doe,1550.0"));
        assertTrue(result.contains("total management Fee: 240.0")); // (2450+1550)*6/100 = 240
    }
} 