package secao10listasparte02;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Listas {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Asimov");
        list.add("Parker");
        list.add("Maria");
        list.add("Alex");
        list.add("Bob");
        list.add("Ana");

        System.out.println("# Listagem original #");
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("--------------------------------------------");

        list.add(2, "Marco"); // Adicionando 1 elemento na listas, passando a posição desejada e o elemento.

        System.out.println("# Listagem add #");
        for (String x : list) { // Para cada String x pertencente a minha lista list eu vou imprimir o valor de x.
            System.out.println(x);
        }

        System.out.println("--------------------------------------------");

        System.out.println("Tamanho da lista antes do remove: " + list.size()); // list.size mostra o tamanho da lista, neste caso vai retornar 7.

        System.out.println("--------------------------------------------");

        // Essa "Ana" é outra instância de string, não sendo a mesma do list.add("Ana").
        list.remove("Ana"); // O remove possui uma operação que é capaz de remover um dado a partir da comparação de valores.
        System.out.println("Tamanho da lista após o remove: " + list.size()); // list.size mostra o tamanho da lista, neste caso vai retornar 6.

        System.out.println("# Nova listagem #");
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("--------------------------------------------");

        list.remove(1); // Removendo por posição
        System.out.println("Tamanho da lista após o remove index/posição [1]: " + list.size()); // list.size mostra o tamanho da lista, neste caso vai retornar 5.

        System.out.println("# Nova listagem #");
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("--------------------------------------------");

        // Removendo por predicado, ou seja, tudo que inicia com determinado valor. Neste exemplo será a letra "M".
        // Leitura: Remover toda string x tal que x.charAt 0 seja igual a M.
        list.removeIf(x -> x.charAt(0) == 'M'); // Isso é uma função lambda que veremos em outros módulos: (x -> x.charAt(0) == 'M');

        for (String x : list) {
            System.out.println("Tamanho da lista após remover com predicado M: " + x);
        }

        System.out.println("--------------------------------------------");

        // Encontrar a posição de um elemento existente
        System.out.println("Index of Bob: " + list.indexOf("Bob"));

        // Encontrar a posição de um elemento inexistente
        System.out.println("Index of Marco: " + list.indexOf("Marco"));

        System.out.println("--------------------------------------------");

        // Converte o list para stream: list.stream()
        // Realiza a operação lambda: .filter(x -> x.charAt(0) == 'A')
        // E converte novamente para lista: .collect(Collectors.toList());
        // Obs: stream não é compatível com list, por isso é necessário oefar o stream e converter para list. Para isso, fazemos o uso do collect.
        List<String> result = list.stream().filter(x -> x.charAt(0) == 'A').collect(Collectors.toList());

        for (String x : result) {
            System.out.println("Tamanho da lista após filtrar pelo predicado A: " + x);
        }

        System.out.println("--------------------------------------------");

        // Encontrando o primeiro elemento da lista começado pela letra A
        String name = list.stream().filter(x -> x.charAt(0) == 'A').findFirst().orElse(null); // Pega o primeiro elemento: .findFirst(). Caso não tiver o elemento retorna null: .orElse(null).
        System.out.println("Encontrando o primeiro elemento da lista começado pela letra A: " + name);

        // Retorna null ao passar filtro inválido
        String nameInvalid = list.stream().filter(x -> x.charAt(0) == 'Z').findFirst().orElse(null);
        System.out.println("Retorna null ao passar filtro inválido: " + nameInvalid);

    }
}
