package secao19gerericssetmap.model01.application;

import secao19gerericssetmap.model01.services.PrintServiceObject;

import java.util.Scanner;

public class ProgramObject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in) ;

        PrintServiceObject ps = new PrintServiceObject();

        System.out.print( "How many values? ");
        int n = sc.nextInt();

        ps.addValue("Maria");

        for (int i = 0; i < n; i++) {
            Integer value = sc.nextInt();
            ps.addValue(value);
        }

        ps.print();
        Integer x = (Integer) ps.first();
        System.out.println("First: " + x);

        sc.close();
    }
}
