/**
 * Represents a property with a name, city, rental amount, owner, and a plot.
 */
public class Property {
    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;
    private Plot plot;

    /**
     * Default constructor
     */
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
        this.plot = new Plot(0, 0, 1, 1);
    }

    /**
     * Constructor that creates a property with given property name, city, rent amount and owner.
     * The plot is created with default values (0,0,1,1)
     * @param propertyName the name of the property
     * @param city the city where the property is located
     * @param rentAmount the rent amount
     * @param owner the owner of the property
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(0, 0, 1, 1);
    }

    /**
     * Constructor that creates a property with given property name, city, rent amount, owner and plot.
     * @param propertyName the name of the property
     * @param city the city where the property is located
     * @param rentAmount the rent amount
     * @param owner the owner of the property
     * @param plot the plot for this property
     */
    public Property(String propertyName, String city, double rentAmount, String owner, Plot plot) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(plot);
    }

    /**
     * Constructor that creates a property with given property name, city, rent amount, owner, x, y, width and depth.
     * The plot is created using the given parameters.
     * @param propertyName the name of the property
     * @param city the city where the property is located
     * @param rentAmount the rent amount
     * @param owner the owner of the property
     * @param x the x-coordinate of the plot
     * @param y the y-coordinate of the plot
     * @param width the width of the plot
     * @param depth the depth of the plot
     */
    public Property(String propertyName, String city, double rentAmount, String owner, int x, int y, int width, int depth) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(x, y, width, depth);
    }

    /**
     * Copy constructor that creates a property from another property
     * @param otherProperty the property to copy from
     */
    public Property(Property otherProperty) {
        this.propertyName = otherProperty.propertyName;
        this.city = otherProperty.city;
        this.rentAmount = otherProperty.rentAmount;
        this.owner = otherProperty.owner;
        this.plot = new Plot(otherProperty.plot);
    }

    /**
     * Gets the property name
     * @return the property name
     */
    public String getPropertyName() {
        return propertyName;
    }

    /**
     * Sets the property name
     * @param propertyName the property name to set
     */
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    /**
     * Gets the city
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city
     * @param city the city to set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the rent amount
     * @return the rent amount
     */
    public double getRentAmount() {
        return rentAmount;
    }

    /**
     * Sets the rent amount
     * @param rentAmount the rent amount to set
     */
    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    /**
     * Gets the owner
     * @return the owner
     */
    public String getOwner() {
        return owner;
    }

    /**
     * Sets the owner
     * @param owner the owner to set
     */
    public void setOwner(String owner) {
        this.owner = owner;
    }

    /**
     * Gets the plot
     * @return the plot
     */
    public Plot getPlot() {
        return plot;
    }

    /**
     * Sets the plot
     * @param plot the plot to set
     */
    public void setPlot(Plot plot) {
        this.plot = new Plot(plot);
    }

    /**
     * Returns a string representation of the property
     * @return a string in the format "propertyName,city,owner,rentAmount"
     */
    public String toString() {
        return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
} 