package com.github.seepick.myuwv.karateUserPoc;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

@UtilityClass
public class CsvReader {

    private static final String USERS_CSV_PATH = "/com/github/seepick/myuwv/karateUserPoc/users.csv";
    private static final int HEADER_LINE_COUNT = 2;

    public List<User> readUsersFromCsv() {
        try {
            URL resource = Users.class.getResource(USERS_CSV_PATH);
            if (resource == null) {
                throw new IOException("Could not read resource at: " + USERS_CSV_PATH);
            }
            return Files.readAllLines(Path.of(resource.toURI())).stream().skip(HEADER_LINE_COUNT).map(CsvReader::userByCsvLine).toList();
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private User userByCsvLine(String line) {
        val split = line.split("\\|");
        val username = split[0].trim();
        val officeString = split[1].trim();
        val office = Arrays.stream(Office.values()).filter(o -> o.name().equalsIgnoreCase(officeString)).findFirst().get();
        val roles = Arrays.stream(split[2].trim().split(",")).map(it -> Arrays.stream(Role.values()).filter(r -> r.name().equalsIgnoreCase(it.trim())).findFirst().get()).toList();
        val token = split[3].trim();
        return new User(username, token, roles, office);
    }
}
