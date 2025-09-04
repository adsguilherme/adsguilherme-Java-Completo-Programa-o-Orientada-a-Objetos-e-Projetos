package secao20programacaofuncionaleexpressoeslambda.model02.application;

import secao20programacaofuncionaleexpressoeslambda.model02.entities.Product;

import java.util.ArrayList;
import java.util.List;

public class ProgramPredicate {

    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));

//        list.removeIf(p -> p.getPrice() >= 100);

//        list.removeIf(new ProductPredicate());

//        list.removeIf(Product::staticProductPredicate); // Method reference (referência para método)

//        list.removeIf(Product::nonStaticProductPredicate);

//        list.removeIf(Product::nonStaticProductPredicate);

//        Predicate<Product> pred = p -> p.getPrice() >= 100.0;
//        list.removeIf(pred);

        list.removeIf(p -> p.getPrice() >= 100.0);
        
        for (Product p : list) {
            System.out.println(p);
        }
    }
}
