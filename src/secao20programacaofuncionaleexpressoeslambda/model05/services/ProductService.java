package secao20programacaofuncionaleexpressoeslambda.model05.services;

import secao20programacaofuncionaleexpressoeslambda.model05.entities.Product;

import java.util.List;
import java.util.function.Predicate;

public class ProductService {

    // Método filteredSum ficou com a responsabilidade da forma de passar o filtro.

    /*public double filteredSum(List<Product> list) {
        double sum = 0.0;
        for (Product p : list) {
            if (p.getName().charAt(0) == 'T') {
                sum += p.getPrice();
            }
        }
        return sum;
    }*/

    // Essa implementação não deixa essa classe ProductService com a responsabilidade do critério de filtro do método filteredSum.
    // Com isso agora fica essa responsabilidade no programa principal.
    public double filteredSum(List<Product> list, Predicate<Product> criteria) {
        double sum = 0.0;
        for (Product p : list) {
            if (criteria.test(p)) {
                sum += p.getPrice();
            }
        }
        return sum;
    }
}
