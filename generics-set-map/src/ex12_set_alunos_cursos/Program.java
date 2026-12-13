package ex12_set_alunos_cursos;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/** Exercício proposto (Set): total de alunos distintos dos cursos A, B e C. */
public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Integer> a = readCourse(sc, "A");
        Set<Integer> b = readCourse(sc, "B");
        Set<Integer> c = readCourse(sc, "C");

        Set<Integer> total = new HashSet<>(a);
        total.addAll(b);   // união: sem repetição
        total.addAll(c);

        System.out.println("Total students: " + total.size());
        sc.close();
    }

    private static Set<Integer> readCourse(Scanner sc, String course) {
        Set<Integer> set = new HashSet<>();
        System.out.print("How many students for course " + course + "? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }
        return set;
    }
}
