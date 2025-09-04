package secao13enumeracoesecomposicao.entities.composition3;

public class OrderItemComposition3 {

    private Integer quantity;
    private Double price;

    private ProductComposition3 product;

    public OrderItemComposition3(){

    }

    public OrderItemComposition3(Integer quantity, Double price, ProductComposition3 product) {
        this.quantity = quantity;
        this.price = price;
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public ProductComposition3 getProduct() {
        return product;
    }

    public void setProduct(ProductComposition3 product) {
        this.product = product;
    }

    public double subTotal() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return getProduct().getName()
                + ", $"
                + String.format("%.2f", price)
                + ", Quantity: "
                + quantity
                + ", Subtotal: $"
                + String.format("%.2f", subTotal());
    }
}
