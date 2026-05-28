package com.ecomove.service;

import com.ecomove.model.User;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserCsvService {

    private static final String FILE_PATH =
        "C:/Users/Maialen/Desktop/3.maila/2Cuatri/Integracion_PBL6/shared/users.csv";

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try {

            ensureFileExists();

            try (BufferedReader br =
                         Files.newBufferedReader(Paths.get(FILE_PATH))) {

                String line;
                boolean firstLine = true;

                while ((line = br.readLine()) != null) {

                    if (firstLine) {
                        firstLine = false;
                        continue;
                    }

                    String[] data = line.split(",");

                    if (data.length < 8) {
                        continue;
                    }

                    User user = new User(
                            Long.parseLong(data[0]),
                            Long.parseLong(data[1]),
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6],
                            data[7]
                    );

                    users.add(user);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return users;
    }

    public void saveUser(User user) {

        try {

            ensureFileExists();

            try (BufferedWriter bw = Files.newBufferedWriter(
                    Paths.get(FILE_PATH),
                    StandardOpenOption.APPEND
            )) {

                bw.newLine();

                bw.write(
                        user.usuarioID() + "," +
                        user.empresaID() + "," +
                        user.nombre() + "," +
                        user.apellido() + "," +
                        user.email() + "," +
                        user.password() + "," +
                        user.modelococheID() + "," +
                        user.publiCiudad()
                );
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Optional<User> findByEmail(String email) {

        return getAllUsers()
                .stream()
                .filter(user -> user.email().equalsIgnoreCase(email))
                .findFirst();
    }

    private void ensureFileExists() throws IOException {

        Path path = Paths.get(FILE_PATH);

        if (!Files.exists(path)) {

            Files.createDirectories(path.getParent());

            Files.write(
                    path,
                    List.of("id,empresaId,nombre,apellido,email,password,coche,ciudad"),
                    StandardOpenOption.CREATE
            );
        }
    }
}