package ex09_set_igualdade;

import ex09_set_igualdade.entities.Product;

import java.util.HashSet;
import java.util.Set;

/** Coleções Hash: primeiro hashCode, se igual confirma com equals. */
public class Program {
    public static void main(String[] args) {
        Set<Product> set = new HashSet<>();
        set.add(new Product("TV", 900.0));
        set.add(new Product("Notebook", 1200.0));
        set.add(new Product("Tablet", 400.0));

        Product prod = new Product("Notebook", 1200.0);
        System.out.println(set.contains(prod));
    }
}
