package pojo;

import java.util.List;


/**
 * Request body POJO for the pricing API.
 *
 * <p>Jackson serialises these fields to JSON automatically when the object is
 * passed to Rest Assured's {@code body(...)}. The nested
 * {@link #priceRequestLines} list becomes a JSON array.
 */
public class PriceRequest {
    // Customer / request identification.
    private String countryCode;
    private String companyCode;
    private String customerBranch;
    private String customerNumber;
    // If true, the pricing call should also place the order.
    private boolean isOrder;
    private String clientSystem;
    // One entry per product being priced.
    private List<PriceRequestLine> priceRequestLines;

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    /** Readable text form - used by System.out.println(request) in the tests. */
    @Override
    public String toString() {
        return "PriceRequest{" +
                "countryCode='" + countryCode + '\'' +
                ", companyCode='" + companyCode + '\'' +
                ", customerBranch='" + customerBranch + '\'' +
                ", customerNumber='" + customerNumber + '\'' +
                ", isOrder=" + isOrder +
                ", clientSystem='" + clientSystem + '\'' +
                ", priceRequestLines=" + priceRequestLines +
                '}';
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public String getCustomerBranch() {
        return customerBranch;
    }

    public void setCustomerBranch(String customerBranch) {
        this.customerBranch = customerBranch;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public boolean isOrder() {
        return isOrder;
    }

    public void setOrder(boolean order) {
        isOrder = order;
    }

    public String getClientSystem() {
        return clientSystem;
    }

    public void setClientSystem(String clientSystem) {
        this.clientSystem = clientSystem;
    }

    public List<PriceRequestLine> getPriceRequestLines() {
        return priceRequestLines;
    }

    public void setPriceRequestLines(List<PriceRequestLine> priceRequestLines) {
        this.priceRequestLines = priceRequestLines;
    }

    // Getters and Setters for all fields...
}