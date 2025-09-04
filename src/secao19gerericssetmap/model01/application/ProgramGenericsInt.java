package secao19gerericssetmap.model01.application;

import secao19gerericssetmap.model01.services.PrintServiceGenerics;

import java.util.Scanner;

public class ProgramGenericsInt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in) ;

        PrintServiceGenerics<Integer> ps = new PrintServiceGenerics<>();

        System.out.print( "How many values? ");
        int n = sc.nextInt();

        // ps.addValue("Maria"); // java: incompatible types: java.lang.String cannot be converted to java.lang.Integer

        for (int i = 0; i < n; i++) {
            Integer value = sc.nextInt();
            ps.addValue(value);
        }

        ps.print();
        Integer x = ps.first();
        System.out.println("First: " + x);

        sc.close();
    }
}
