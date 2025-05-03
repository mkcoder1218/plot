/**
 * Represents a plot of land with x,y coordinates, width and depth
 */
public class Plot {
    private int x;
    private int y;
    private int width;
    private int depth;

    /**
     * Default constructor, creates a Plot with x=0, y=0, width=1, depth=1
     */
    public Plot() {
        this.x = 0;
        this.y = 0;
        this.width = 1;
        this.depth = 1;
    }

    /**
     * Constructor that creates a Plot with given x, y, width, depth
     * @param x x-coordinate of the upper-left corner
     * @param y y-coordinate of the upper-left corner
     * @param width width of the plot
     * @param depth depth of the plot
     */
    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    /**
     * Copy constructor that creates a Plot from another Plot
     * @param otherPlot the plot to copy from
     */
    public Plot(Plot otherPlot) {
        this.x = otherPlot.x;
        this.y = otherPlot.y;
        this.width = otherPlot.width;
        this.depth = otherPlot.depth;
    }

    /**
     * Gets the x-coordinate
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x-coordinate
     * @param x the x-coordinate to set
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the y-coordinate
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y-coordinate
     * @param y the y-coordinate to set
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Gets the width
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Sets the width
     * @param width the width to set
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Gets the depth
     * @return the depth
     */
    public int getDepth() {
        return depth;
    }

    /**
     * Sets the depth
     * @param depth the depth to set
     */
    public void setDepth(int depth) {
        this.depth = depth;
    }

    /**
     * Checks if this plot overlaps with the given plot
     * @param plot the plot to check for overlap
     * @return true if the plots overlap, false otherwise
     */
    public boolean overlaps(Plot plot) {
        // Check if one plot is completely to the left/right/above/below the other
        if (this.x + this.width <= plot.x || plot.x + plot.width <= this.x || 
            this.y + this.depth <= plot.y || plot.y + plot.depth <= this.y) {
            return false;
        }
        return true;
    }

    /**
     * Checks if this plot encompasses the given plot
     * @param plot the plot to check if it's encompassed
     * @return true if this plot encompasses the given plot, false otherwise
     */
    public boolean encompasses(Plot plot) {
        return (this.x <= plot.x && this.y <= plot.y && 
                this.x + this.width >= plot.x + plot.width && 
                this.y + this.depth >= plot.y + plot.depth);
    }

    /**
     * Returns a string representation of the plot
     * @return a string in the format "x,y,width,depth"
     */
    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
} 