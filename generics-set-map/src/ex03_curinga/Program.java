package ex03_curinga;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Tipos curinga: List<?> é o supertipo de qualquer tipo de lista. */
public class Program {
    public static void main(String[] args) {
        // Generics são invariantes:
        List<Object> myObjs = new ArrayList<Object>();
        List<Integer> myNumbers = new ArrayList<Integer>();
        // myObjs = myNumbers; // erro de compilação

        List<?> anyList = new ArrayList<Object>();
        anyList = myNumbers;   // OK com curinga

        // Método que recebe lista de "qualquer tipo"
        List<Integer> myInts = Arrays.asList(5, 2, 10);
        printList(myInts);

        List<String> myStrs = Arrays.asList("Maria", "Alex", "Bob");
        printList(myStrs);

        // Não é possível adicionar a uma coleção de tipo curinga:
        List<?> list = new ArrayList<Integer>();
        // list.add(3); // erro de compilação: o compilador não sabe o tipo específico
    }

    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}
