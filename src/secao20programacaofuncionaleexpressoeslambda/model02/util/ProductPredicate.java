package secao20programacaofuncionaleexpressoeslambda.model02.util;

import secao20programacaofuncionaleexpressoeslambda.model02.entities.Product;

import java.util.function.Predicate;

public class ProductPredicate implements Predicate<Product> {

    @Override
    public boolean test(Product p) {
        return p.getPrice() >= 100.0;
    }
}
