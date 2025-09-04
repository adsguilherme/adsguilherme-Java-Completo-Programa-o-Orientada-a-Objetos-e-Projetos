package secao09construtoresthissobrecargaencapsulament;

import secao09construtoresthissobrecargaencapsulament.entities.Product02;

import java.util.Locale;
import java.util.Scanner;

public class ProgramProduct02 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Product product = new Product();

        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity in stock: ");
        int quantity = sc.nextInt();

        Product02 product = new Product02(name, price, quantity);

        // Getters e Setters
        product.setName("Computer");
        System.out.println("Update name: " + product.getName());

        product.setPrice(1200.00);
        System.out.println("Update price: " + product.getPrice());

        System.out.println("Update quantity: " + product.getQuantity());

        System.out.println();
        //System.out.println(product.name + ", " + product.price + ", " + product.quantity);
        //System.out.println(product.toSring());
        System.out.println("Product data: " + product.toSring());

        System.out.println();
        System.out.println("Enter the number of products to be added in stock: ");
        quantity = sc.nextInt();
        product.addProducts(quantity);

        System.out.println();
        System.out.println("Update data: " + product.toSring());

        System.out.println();
        System.out.println("Enter the number of products to be removed in stock: ");
        quantity = sc.nextInt();
        product.removeProducts(quantity);

        System.out.println();
        System.out.println("Update data: " + product.toSring());

        sc.close();
    }
}

