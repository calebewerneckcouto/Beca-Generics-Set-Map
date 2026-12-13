package ex04_curingas_delimitados;

import ex04_curingas_delimitados.entities.Circle;
import ex04_curingas_delimitados.entities.Rectangle;
import ex04_curingas_delimitados.entities.Shape;

import java.util.ArrayList;
import java.util.List;

/**
 * Soma das áreas de uma lista de figuras.
 * Impróprio: totalArea(List<Shape>) -> não aceita List<Circle>
 * Impróprio: totalArea(List<?>)     -> não sabe que é Shape
 * Correto:   totalArea(List<? extends Shape>)
 */
public class Program {
    public static void main(String[] args) {
        List<Shape> myShapes = new ArrayList<>();
        myShapes.add(new Rectangle(3.0, 2.0));
        myShapes.add(new Circle(2.0));

        List<Circle> myCircles = new ArrayList<>();
        myCircles.add(new Circle(2.0));
        myCircles.add(new Circle(3.0));

        System.out.printf("Total area (shapes): %.2f%n", totalArea(myShapes));
        System.out.printf("Total area (circles): %.2f%n", totalArea(myCircles));
    }

    public static double totalArea(List<? extends Shape> list) {
        // list.add(new Rectangle(3.0, 4.0)); // erro: não é possível adicionar
        double sum = 0.0;
        for (Shape s : list) {
            sum += s.area();
        }
        return sum;
    }
}
