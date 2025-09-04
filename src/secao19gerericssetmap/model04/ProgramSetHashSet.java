package secao19gerericssetmap.model04;

import java.util.HashSet;
import java.util.Set;

public class ProgramSetHashSet {
    public static void main(String[] args) {

        Set<String> set = new HashSet<>();

        set.add("Notebook");
        set.add("Tv");
        set.add("Tablet");

        System.out.println(set.contains("Notebook"));

        for (String p : set) {
            System.out.println(p);
        }
    }
}


