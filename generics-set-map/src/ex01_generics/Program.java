package ex01_generics;

import ex01_generics.services.PrintService;

import java.util.Scanner;

/**
 * Problemas motivadores 1 e 2 + solução com generics.
 * Lê N inteiros (troque Integer por String para ler nomes), imprime e mostra o primeiro.
 */
public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PrintService<Integer> ps = new PrintService<>();

        System.out.print("How many values? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            ps.addValue(sc.nextInt());
        }

        ps.print();
        Integer x = ps.first();          // sem casting: type safety
        System.out.println("First: " + x);

        sc.close();
    }
}
