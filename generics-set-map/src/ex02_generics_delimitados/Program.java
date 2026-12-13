package ex02_generics_delimitados;

import ex02_generics_delimitados.entities.Product;
import ex02_generics_delimitados.services.CalculationService;
import util.FileInput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Lê produtos de um arquivo e mostra o mais caro (genéricos delimitados). */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        String path = FileInput.askPath(sc, "data/products.csv");

        List<Product> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                list.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            Product x = CalculationService.max(list);
            System.out.println("Most expensive:");
            System.out.println(x);

            // Nota: o Java já possui Collections.max(list)
            System.out.println("Collections.max: " + Collections.max(list));
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
