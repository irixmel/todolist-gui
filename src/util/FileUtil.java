package util;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private static final String FILE_NAME = "tasks.txt";

    public static void saveTasks(List<String> tasks) {
        try {
            Files.write(Path.of(FILE_NAME), tasks);
        } catch (IOException e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }

    public static List<String> loadTasks() {
        try {
            Path path = Path.of(FILE_NAME);
            if (Files.exists(path)) {
                return Files.readAllLines(path);
            }
        } catch (IOException e) {
            System.out.println("Помилка завантаження: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
