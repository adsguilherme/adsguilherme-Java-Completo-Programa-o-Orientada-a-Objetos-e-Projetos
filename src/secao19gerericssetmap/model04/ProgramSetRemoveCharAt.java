package secao19gerericssetmap.model04;

import java.util.LinkedHashSet;
import java.util.Set;

public class ProgramSetRemoveCharAt {
    public static void main(String[] args) {

        Set<String> set = new LinkedHashSet<>();

        set.add("Tv");
        set.add("Tablet");
        set.add("Notebook"); // Vai retornar apenas a Tv

        set.removeIf(p -> p.charAt(0) == 'T' ); // Uso de predicado

        System.out.println(set.contains("Notebook"));

        for (String p : set) {
            System.out.println(p);
        }
    }
}


