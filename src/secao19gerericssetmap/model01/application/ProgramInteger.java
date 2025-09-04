package secao19gerericssetmap.model01.application;

import secao19gerericssetmap.model01.services.PrintServiceInteger;

import java.util.Scanner;

public class ProgramInteger {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in) ;

        PrintServiceInteger ps = new PrintServiceInteger();

        System.out.print( "How many values? ");
        int n = sc.nextInt();

        for (int i = 0; i< n; i++) {
            int value = sc.nextInt();
            ps.addValue(value);
        }

        ps.print();
        System.out.println("First: " + ps.first());

        sc.close();
    }
}
