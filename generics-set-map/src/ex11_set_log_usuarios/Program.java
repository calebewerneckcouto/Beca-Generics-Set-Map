package ex11_set_log_usuarios;

import ex11_set_log_usuarios.entities.LogEntry;
import util.FileInput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/** Exercício resolvido (Set): quantos usuários distintos acessaram o site. */
public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = FileInput.askPath(sc, "data/log.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            Set<LogEntry> set = new HashSet<>();

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(" ");
                String username = fields[0];
                Instant moment = Instant.parse(fields[1]);   // ISO 8601
                set.add(new LogEntry(username, moment));
                line = br.readLine();
            }
            System.out.println("Total users: " + set.size());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
