package Prackt9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Task1_Files {
    public static void main(String[] args) {
        Path dirPath = Path.of("my_files");
        Path usersFile = dirPath.resolve("users.txt");
        Path extraFile = dirPath.resolve("notes.txt");

        Scanner scanner = new Scanner(System.in);

        try {
            Files.createDirectories(dirPath);
            if (!Files.exists(usersFile)) {
                Files.createFile(usersFile);
            }
            if (!Files.exists(extraFile)) {
                Files.createFile(extraFile);
            }
            System.out.println("Директорію та файли створено: " + dirPath.toAbsolutePath());

            try (BufferedWriter writer = Files.newBufferedWriter(usersFile)) {
                writer.write("Максим, 19, чоловіча");
                writer.newLine();
                writer.write("Олена, 20, жіноча");
                writer.newLine();
                writer.write("Андрій, 21, чоловіча");
            }
            System.out.println("Дані користувачів записано у " + usersFile.getFileName());

            int lineCount = 0;
            System.out.println("\n--- Вміст файлу users.txt ---");
            try (BufferedReader reader = Files.newBufferedReader(usersFile)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                    lineCount++;
                }
            }
            System.out.println("Кількість рядків у файлі: " + lineCount);

            System.out.print("\nВведіть шлях для копії файлу (наприклад, my_files/copy.txt): ");
            String targetInput = scanner.nextLine();
            Path targetPath = Path.of(targetInput);

            if (targetPath.getParent() != null) {
                Files.createDirectories(targetPath.getParent());
            }

            Files.copy(usersFile, targetPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Файл успішно скопійовано у: " + targetPath.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлами: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
