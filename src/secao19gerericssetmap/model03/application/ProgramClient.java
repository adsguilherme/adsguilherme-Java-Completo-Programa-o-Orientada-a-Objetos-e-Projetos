package secao19gerericssetmap.model03.application;

import secao19gerericssetmap.model03.entities.Client;

public class ProgramClient {

    public static void main(String[] args) {

        Client c1 = new Client("Maria", "maria@gmail.com");
        Client c2 = new Client("Maria", "maria@gmail.com");

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c1.equals(c2)); // Comparando conteúdo
        System.out.println(c1 == c2); // Comparando referência de memória da posição dos objetos no heap
    }
}
