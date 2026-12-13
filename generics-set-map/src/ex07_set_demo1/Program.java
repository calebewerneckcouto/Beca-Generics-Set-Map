package ex07_set_demo1;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/** Set básico. Troque HashSet por TreeSet ou LinkedHashSet e compare a ordem. */
public class Program {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("TV");
        set.add("Notebook");
        set.add("Tablet");

        System.out.println(set.contains("Notebook"));
        for (String p : set) {
            System.out.println(p);
        }

        System.out.println("TreeSet (ordenado): " + new TreeSet<>(set));

        Set<String> linked = new LinkedHashSet<>();
        linked.add("TV");
        linked.add("Notebook");
        linked.add("Tablet");
        System.out.println("LinkedHashSet (ordem de inserção): " + linked);

        linked.removeIf(x -> x.charAt(0) == 'T');
        System.out.println("Após removeIf(começa com 'T'): " + linked);
    }
}
