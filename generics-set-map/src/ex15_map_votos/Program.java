package ex15_map_votos;

import util.FileInput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/** Exercício proposto (Map): total de votos por candidato. */
public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = FileInput.askPath(sc, "data/votes.csv");

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            // LinkedHashMap mantém a ordem em que os candidatos aparecem
            Map<String, Integer> votes = new LinkedHashMap<>();

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                String name = fields[0];
                int count = Integer.parseInt(fields[1]);

                if (votes.containsKey(name)) {
                    votes.put(name, votes.get(name) + count);
                } else {
                    votes.put(name, count);
                }
                line = br.readLine();
            }

            for (String key : votes.keySet()) {
                System.out.println(key + ": " + votes.get(key));
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
