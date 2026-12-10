package basics.designpattern.builder;

/**
 * Builder-pattern example: assemble a Product step by step instead of calling a
 * constructor with many parameters.
 *
 * <p>{@link ProductBuilder} collects the values and {@code Build()} creates the
 * immutable-ish Product at the end.
 */
public  class Product {

    String productName;
    double productPrice;
    String prodDescription;

    //Private Constructor
    // NOTE: only prodDescription is copied; name and price are lost.
    public Product(ProductBuilder productBuilder){
        this.prodDescription=productBuilder.prodDescription;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", prodDescription='" + prodDescription + '\'' +
                '}';
    }

    /** Collects Product fields; each setter returns {@code this} for chaining. */
    static class ProductBuilder{
        String productName;
        double productPrice;
        String prodDescription;
        public ProductBuilder(String prodDescription) {
            this.prodDescription = prodDescription;
        }

        public ProductBuilder() {}

        public ProductBuilder setProdDescription(String prodDescription) {
            this.prodDescription= prodDescription;
            return this;
        }

        /** Final step: creates the Product from the collected values. */
        public Product Build(){
            return new Product(this);
        }

        public ProductBuilder setProductName(String productName) {
            this.productName = productName;
            return this;
        }

        public ProductBuilder setProductPrice(double productPrice) {
            this.productPrice = productPrice;
            return this;
        }
    }

}
