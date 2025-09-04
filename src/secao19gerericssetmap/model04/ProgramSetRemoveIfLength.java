package secao19gerericssetmap.model04;

import java.util.LinkedHashSet;
import java.util.Set;

public class ProgramSetRemoveIfLength {
    public static void main(String[] args) {

        Set<String> set = new LinkedHashSet<>();

        set.add("Tv"); // Vai retornar apenas a Tv pois o length é < que 3
        set.add("Tablet"); // length >= a 3
        set.add("Notebook"); // length >= a 3

        set.removeIf(p -> p.length() >= 3 ); // Uso de predicado

        System.out.println(set.contains("Notebook"));

        for (String p : set) {
            System.out.println(p);
        }
    }
}


