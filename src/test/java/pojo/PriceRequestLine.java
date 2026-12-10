package pojo;

/**
 * One product line inside a {@link PriceRequest}.
 * Serialised by Jackson as an object with "ingramPartNumber" and "quantity".
 */
public class PriceRequestLine {
    // JSON property names follow the getter names.
    private String ingramPartNumber;
    private int quantity;

    // Constructors, Getters, and Setters
    /** Shortcut constructor; "partNumber" is stored in the ingramPartNumber field. */
    public PriceRequestLine(String partNumber, int qty) {
        this.ingramPartNumber = partNumber;
        this.quantity = qty;
    }

    public String getIngramPartNumber() {
        return ingramPartNumber;
    }

    public void setIngramPartNumber(String ingramPartNumber) {
        this.ingramPartNumber = ingramPartNumber;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "PriceRequestLine{" +
                "ingramPartNumber='" + ingramPartNumber + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}