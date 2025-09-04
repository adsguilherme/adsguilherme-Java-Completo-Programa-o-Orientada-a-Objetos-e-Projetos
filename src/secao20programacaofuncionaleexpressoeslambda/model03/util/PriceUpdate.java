package secao20programacaofuncionaleexpressoeslambda.model03.util;

import secao20programacaofuncionaleexpressoeslambda.model03.entities.Product;

import java.util.function.Consumer;

public class PriceUpdate implements Consumer<Product> {

    @Override
    public void accept(Product p) {
        p.setPrice(p.getPrice() * 1.1); // 1.1 equivale a 10%
    }
}
