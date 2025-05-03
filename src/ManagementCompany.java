/**
 * Represents a management company that manages properties
 */
public class ManagementCompany {
    public final int MAX_PROPERTY = 5;
    private final int MGMT_WIDTH = 10;
    private final int MGMT_DEPTH = 10;
    
    private String name;
    private String taxID;
    private double mgmFee;
    private Property[] properties;
    private Plot plot;
    private int numberOfProperties;

    /**
     * Default constructor
     */
    public ManagementCompany() {
        this.name = "";
        this.taxID = "";
        this.mgmFee = 0;
        this.properties = new Property[MAX_PROPERTY];
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.numberOfProperties = 0;
    }

    /**
     * Constructor that creates a ManagementCompany with given name, taxID, and management fee
     * Plot is created with default values (0,0,10,10)
     * @param name the name of the management company
     * @param taxID the tax ID of the management company
     * @param mgmFee the management fee percentage
     */
    public ManagementCompany(String name, String taxID, double mgmFee) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFee = mgmFee;
        this.properties = new Property[MAX_PROPERTY];
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.numberOfProperties = 0;
    }

    /**
     * Constructor that creates a ManagementCompany with given name, taxID, management fee, x, y, width, depth
     * @param name the name of the management company
     * @param taxID the tax ID of the management company
     * @param mgmFee the management fee percentage
     * @param x the x-coordinate of the management company plot
     * @param y the y-coordinate of the management company plot
     * @param width the width of the management company plot
     * @param depth the depth of the management company plot
     */
    public ManagementCompany(String name, String taxID, double mgmFee, int x, int y, int width, int depth) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFee = mgmFee;
        this.properties = new Property[MAX_PROPERTY];
        this.plot = new Plot(x, y, width, depth);
        this.numberOfProperties = 0;
    }

    /**
     * Copy constructor
     * @param otherCompany the management company to copy from
     */
    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.name;
        this.taxID = otherCompany.taxID;
        this.mgmFee = otherCompany.mgmFee;
        this.properties = new Property[MAX_PROPERTY];
        for (int i = 0; i < otherCompany.numberOfProperties; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
        this.plot = new Plot(otherCompany.plot);
        this.numberOfProperties = otherCompany.numberOfProperties;
    }

    /**
     * Adds a property to the properties array
     * @param property the property to add
     * @return -1 if the array is full
     *         -2 if the property is null
     *         -3 if the plot is not encompassed by the management company plot
     *         -4 if the property plot overlaps with any other property plot
     *         index in the array where the property was added
     */
    public int addProperty(Property property) {
        if (numberOfProperties >= MAX_PROPERTY) {
            return -1;
        }
        
        if (property == null) {
            return -2;
        }
        
        if (!plot.encompasses(property.getPlot())) {
            return -3;
        }
        
        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i].getPlot().overlaps(property.getPlot())) {
                return -4;
            }
        }
        
        properties[numberOfProperties] = new Property(property);
        return numberOfProperties++;
    }

    /**
     * Adds a property to the properties array using property parameters
     * @param name the name of the property
     * @param city the city where the property is located
     * @param rent the rent amount
     * @param owner the owner of the property
     * @return the result of calling addProperty(Property)
     */
    public int addProperty(String name, String city, double rent, String owner) {
        Property p = new Property(name, city, rent, owner);
        return addProperty(p);
    }

    /**
     * Adds a property to the properties array using property and plot parameters
     * @param name the name of the property
     * @param city the city where the property is located
     * @param rent the rent amount
     * @param owner the owner of the property
     * @param x the x-coordinate of the property plot
     * @param y the y-coordinate of the property plot
     * @param width the width of the property plot
     * @param depth the depth of the property plot
     * @return the result of calling addProperty(Property)
     */
    public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
        Property p = new Property(name, city, rent, owner, x, y, width, depth);
        return addProperty(p);
    }

    /**
     * Removes the last property in the properties array
     */
    public void removeLastProperty() {
        if (numberOfProperties > 0) {
            properties[numberOfProperties - 1] = null;
            numberOfProperties--;
        }
    }

    /**
     * Gets the total rent of all properties
     * @return the sum of all rent amounts
     */
    public double getTotalRent() {
        double totalRent = 0;
        for (int i = 0; i < numberOfProperties; i++) {
            totalRent += properties[i].getRentAmount();
        }
        return totalRent;
    }

    /**
     * Gets the property with the highest rent amount
     * @return the property with the highest rent, or null if there are no properties
     */
    public Property getHighestRentProperty() {
        if (numberOfProperties == 0) {
            return null;
        }
        
        int maxIndex = 0;
        for (int i = 1; i < numberOfProperties; i++) {
            if (properties[i].getRentAmount() > properties[maxIndex].getRentAmount()) {
                maxIndex = i;
            }
        }
        return properties[maxIndex];
    }

    /**
     * Returns true if the management company has reached the max number of properties
     * @return true if the properties array is full, false otherwise
     */
    public boolean isPropertiesFull() {
        return numberOfProperties >= MAX_PROPERTY;
    }

    /**
     * Gets the number of properties
     * @return the number of properties
     */
    public int getPropertiesCount() {
        return numberOfProperties;
    }

    /**
     * Checks if the management fee is valid
     * @return true if the management fee is between 0 and 100 (inclusive), false otherwise
     */
    public boolean isManagementFeeValid() {
        return mgmFee >= 0 && mgmFee <= 100;
    }

    /**
     * Gets the name of the management company
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the management company
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the tax ID
     * @return the tax ID
     */
    public String getTaxID() {
        return taxID;
    }

    /**
     * Sets the tax ID
     * @param taxID the tax ID to set
     */
    public void setTaxID(String taxID) {
        this.taxID = taxID;
    }

    /**
     * Gets the management fee percentage
     * @return the management fee percentage
     */
    public double getMgmFee() {
        return mgmFee;
    }

    /**
     * Sets the management fee percentage
     * @param mgmFee the management fee percentage to set
     */
    public void setMgmFee(double mgmFee) {
        this.mgmFee = mgmFee;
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
     * Gets the properties array
     * @return the properties array
     */
    public Property[] getProperties() {
        return properties;
    }

    /**
     * Gets the maximum number of properties
     * @return the maximum number of properties
     */
    public int getMAX_PROPERTY() {
        return MAX_PROPERTY;
    }

    /**
     * Returns a string representation of the management company
     * @return a string with the list of properties and the total management fee
     */
    public String toString() {
        String result = "List of the properties for " + name + ", taxID: " + taxID + "\n";
        result += "______________________________________________________\n";
        
        for (int i = 0; i < numberOfProperties; i++) {
            result += properties[i].toString() + "\n";
        }
        
        result += "______________________________________________________\n";
        result += "total management Fee: " + (getTotalRent() * mgmFee / 100);
        
        return result;
    }
} 