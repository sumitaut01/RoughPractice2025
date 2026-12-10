package basics.designpattern.builder;

/**
 * Shows the fluent builder API: chain setters, then call {@code Build()}.
 *
 * <p>NOTE: the printed comment below is stale. Because the second
 * {@code setProdDescription("description")} runs last, the actual output is
 * {@code prodDescription='description'}; productName and productPrice are never
 * copied into the Product by the constructor.
 */
public class ClientDemo {
    public static void main(String[] args) {
     Product product=new Product.ProductBuilder()
             .setProdDescription("from model")
             .setProductName("dummy product")
             .setProdDescription("description")
             .Build();
        System.out.println(product.toString());//Product{productName='null', productPrice=0.0, prodDescription='description'}
    }
}
