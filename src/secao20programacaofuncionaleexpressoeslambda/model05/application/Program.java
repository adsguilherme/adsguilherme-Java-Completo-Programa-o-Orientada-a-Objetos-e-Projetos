package secao20programacaofuncionaleexpressoeslambda.model05.application;

import secao20programacaofuncionaleexpressoeslambda.model05.entities.Product;
import secao20programacaofuncionaleexpressoeslambda.model05.services.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US) ;

        List<Product> list = new ArrayList<>();

        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));

        ProductService ps = new ProductService();

//        double sum = ps.filteredSum(list);

        double sum = ps.filteredSum(list, p -> p.getName().charAt(0) == 'M'); // Agora o critério de filtro fica no programa principal, e a classe ProductService com seu método filteredSum podem ser chamamos por qualquer parte da aplicação, sem que a alteração seja feita por lá. Tornando assim a classe e o método fechados e confiáveis.

         // Caso queira fazer o filtro por outro atributo, agora pelo preço, basta alterar aqui no programa principal.
//        double sum = ps.filteredSum(list, p -> p.getPrice() < 100.0);

        System.out.println("Sum = " + String.format("%.2f", sum));
    }
}
