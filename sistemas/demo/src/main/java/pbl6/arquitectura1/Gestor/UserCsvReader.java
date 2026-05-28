package pbl6.arquitectura1.Gestor;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UserCsvReader {

    private static final String FILE_PATH =
            Paths.get("shared", "users.csv").toString();

    public void readUsers() {

        try (BufferedReader br =
                     Files.newBufferedReader(Paths.get(FILE_PATH))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}