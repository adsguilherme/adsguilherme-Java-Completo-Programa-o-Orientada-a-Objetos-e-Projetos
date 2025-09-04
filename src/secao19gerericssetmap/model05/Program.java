package secao19gerericssetmap.model05;

import java.util.HashSet;
import java.util.Set;

public class Program {

    public static void main(String[] args) {

        Set<Product> set = new HashSet<>();

        set.add(new Product("TV", 900.0));
        set.add(new Product("Notebook", 1200.0));
        set.add(new Product("Tablet", 400.0));

        Product prod = new Product("Notebook", 1200.0);

        // Quando a comparação é por referência de ponteiro o retorno será false.
        // Quando a comparação é conteúdo o retorno será true. Mas para isso precisa ser adicionado o equals() and hashCode()
        System.out.println(set.contains(prod));
    }
}

