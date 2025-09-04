package secao09construtoresthissobrecargaencapsulament.entities;

public class Product02 {

   String name;
   double price;
   int quantity;

    //Construtor
    public Product02(String name, double price, int quantity) { // Os parãmetros do construtor recebem os mesmo nomes dos atributos (por convesão usamos dessa forma).
        this.name = name; // This é uma referência para o objeto, ou seja, está referenciando o atributo do objeto (linhas 5,6 e 7). Se não passar o this, irá referenciar o parâmetro do método (linha 10).
        this.price = price;
        this.quantity = quantity;
    }

    // Sobrecarga
    public Product02(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Sobrecarga
    public Product02() {
    }

    // Getters e Setters
    public void setName(String name) { // set: altera valor
        this.name = name;
    }

    public String getName() { // get: pega/obtem/retorna o valor
        return name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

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

