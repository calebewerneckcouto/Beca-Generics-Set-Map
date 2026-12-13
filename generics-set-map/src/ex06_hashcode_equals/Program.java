package ex06_hashcode_equals;

import ex06_hashcode_equals.entities.Client;

/** equals (lento, 100%) e hashCode (rápido, pode haver colisão). */
public class Program {
    public static void main(String[] args) {
        String a = "Maria";
        String b = "Alex";
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.hashCode(): " + a.hashCode());
        System.out.println("b.hashCode(): " + b.hashCode());

        Client c1 = new Client("Maria", "maria@gmail.com");
        Client c2 = new Client("Maria", "maria@gmail.com");

        System.out.println("c1.hashCode(): " + c1.hashCode());
        System.out.println("c2.hashCode(): " + c2.hashCode());
        System.out.println("c1.equals(c2): " + c1.equals(c2));
        System.out.println("c1 == c2: " + (c1 == c2) + "  (compara referências)");
    }
}
