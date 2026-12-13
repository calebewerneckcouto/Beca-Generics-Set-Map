package ex05_get_put;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Princípio get/put: extends = covariância (get), super = contravariância (put). */
public class Program {
    public static void main(String[] args) {
        // Covariância
        List<Integer> intList = new ArrayList<>();
        intList.add(10);
        intList.add(5);
        List<? extends Number> list = intList;
        Number x = list.get(0);     // get - OK
        // list.add(20);            // put - ERRO de compilação
        System.out.println("Covariance get: " + x);

        // Contravariância
        List<Object> objs = new ArrayList<>();
        objs.add("Maria");
        objs.add("Alex");
        List<? super Number> myNums = objs;
        myNums.add(10);             // put - OK
        myNums.add(3.14);
        // Number y = myNums.get(0); // get - ERRO de compilação
        System.out.println("Contravariance put: " + objs);

        // Cópia entre listas
        List<Integer> myInts = Arrays.asList(1, 2, 3, 4);
        List<Double> myDoubles = Arrays.asList(3.14, 6.28);
        List<Object> myObjs = new ArrayList<>();

        copy(myInts, myObjs);
        printList(myObjs);
        copy(myDoubles, myObjs);
        printList(myObjs);
    }

    public static void copy(List<? extends Number> source, List<? super Number> destiny) {
        for (Number number : source) {
            destiny.add(number);
        }
    }

    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.print(obj + " ");
        }
        System.out.println();
    }
}
