import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Test class for Plot
 */
public class PlotTestStudent {
    private Plot plot1, plot2, plot3, plot4, plot5;

    @Before
    public void setUp() {
        plot1 = new Plot(2, 2, 6, 6);
        plot2 = new Plot(3, 3, 4, 4);
        plot3 = new Plot(1, 1, 2, 2);
        plot4 = new Plot(9, 9, 2, 2);
        plot5 = new Plot();  // Default constructor (0,0,1,1)
    }

    @Test
    public void testDefaultConstructor() {
        Plot defaultPlot = new Plot();
        assertEquals(0, defaultPlot.getX());
        assertEquals(0, defaultPlot.getY());
        assertEquals(1, defaultPlot.getWidth());
        assertEquals(1, defaultPlot.getDepth());
    }

    @Test
    public void testParameterizedConstructor() {
        Plot paramPlot = new Plot(5, 10, 15, 20);
        assertEquals(5, paramPlot.getX());
        assertEquals(10, paramPlot.getY());
        assertEquals(15, paramPlot.getWidth());
        assertEquals(20, paramPlot.getDepth());
    }

    @Test
    public void testCopyConstructor() {
        Plot original = new Plot(3, 4, 5, 6);
        Plot copy = new Plot(original);
        assertEquals(original.getX(), copy.getX());
        assertEquals(original.getY(), copy.getY());
        assertEquals(original.getWidth(), copy.getWidth());
        assertEquals(original.getDepth(), copy.getDepth());
        
        // Verify it's a deep copy by changing the original
        original.setX(10);
        assertEquals(3, copy.getX()); // Copy should not be affected
    }

    @Test
    public void testSettersAndGetters() {
        Plot p = new Plot();
        p.setX(5);
        p.setY(10);
        p.setWidth(15);
        p.setDepth(20);
        
        assertEquals(5, p.getX());
        assertEquals(10, p.getY());
        assertEquals(15, p.getWidth());
        assertEquals(20, p.getDepth());
    }

    @Test
    public void testOverlaps() {
        // Test overlapping plots
        assertTrue("Plot 1 should overlap with Plot 2", plot1.overlaps(plot2)); // plot2 is inside plot1
        assertTrue("Plot 2 should overlap with Plot 1", plot2.overlaps(plot1)); // symmetric relation
        
        // Create a plot that partially overlaps with plot1
        Plot overlapPlot = new Plot(7, 3, 4, 4); // This should overlap with plot1 (2,2,6,6)
        assertTrue("Plot 1 should overlap with overlap plot", plot1.overlaps(overlapPlot));

        // Test plots that don't overlap
        assertFalse("Plot 1 should not overlap with Plot 4", plot1.overlaps(plot4)); // Completely separate
        assertFalse("Plot 3 should not overlap with Plot 4", plot3.overlaps(plot4)); // Completely separate
    }

    @Test
    public void testEncompasses() {
        // Test plot that encompasses another
        assertTrue(plot1.encompasses(plot2)); // plot2 is inside plot1
        assertFalse(plot2.encompasses(plot1)); // plot1 is not inside plot2
        
        // Test plot that encompasses itself
        assertTrue(plot1.encompasses(new Plot(plot1))); // Same plot

        // Test plots that don't encompass each other
        assertFalse(plot1.encompasses(plot4)); // Completely separate
        assertFalse(plot3.encompasses(plot1)); // Overlaps but doesn't encompass
    }

    @Test
    public void testToString() {
        Plot testPlot = new Plot(2, 3, 4, 5);
        assertEquals("2,3,4,5", testPlot.toString());
        
        Plot defaultPlot = new Plot();
        assertEquals("0,0,1,1", defaultPlot.toString());
    }
} 