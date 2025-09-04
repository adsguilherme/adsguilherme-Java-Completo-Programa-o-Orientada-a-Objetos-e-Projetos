package secao08introducaopoo.entities;

public class Product {

    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock(){
        return price * quantity;
    }

    public void addProducts(int quantity) {
        this.quantity += quantity; // Estou sendo explicito e informando que quero acessar o atributo da classe (linha 7)
    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    public String toSring(){
        return  name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
