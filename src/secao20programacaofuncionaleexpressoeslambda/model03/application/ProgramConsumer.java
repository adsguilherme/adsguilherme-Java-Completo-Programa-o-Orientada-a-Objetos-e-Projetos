package secao20programacaofuncionaleexpressoeslambda.model03.application;

import secao20programacaofuncionaleexpressoeslambda.model03.entities.Product;

import java.util.ArrayList;
import java.util.List;

public class ProgramConsumer {

    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));

//        list.forEach(new PriceUpdate());
//        list.forEach(System.out::println);

//        list.forEach(Product::staticPriceUpdate);
//        list.forEach(System.out::println);

//        list.forEach(Product::nonStaticPriceUpdate);
//        list.forEach(System.out::println);

        /*
        Consumer<Product> cons = p -> { // Aqui podemos apgar as { } devido o código ter apenas uma linha, ficando opcional a escolha de manter ou não.
            p.setPrice(p.getPrice() * 1.1);
        };

        list.forEach(cons);
        list.forEach(System.out::println);
        */

        list.forEach(p -> p.setPrice(p.getPrice() * 1.1));
        list.forEach(System.out::println);

    }
}
