package Prackt9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task2_Replace {
    public static void main(String[] args) {
        Path dirPath = Path.of("my_files");
        Path sourceFile = dirPath.resolve("example.txt");
        Path resultFile = dirPath.resolve("result.txt");

        try {
            Files.createDirectories(dirPath);

            try (BufferedWriter writer = Files.newBufferedWriter(sourceFile)) {
                writer.write("The student is reading a book in the library.");
                writer.newLine();
                writer.write("Every student in the class is preparing for the exam.");
                writer.newLine();
                writer.write("The student asked the teacher for help with the assignment.");
            }

            try (BufferedReader reader = Files.newBufferedReader(sourceFile);
                 BufferedWriter writer = Files.newBufferedWriter(resultFile)) {

                String line;
                System.out.println("--- Результат заміни ---");
                while ((line = reader.readLine()) != null) {
                    String updatedLine = line.replace("student", "kursant");
                    writer.write(updatedLine);
                    writer.newLine();
                    System.out.println(updatedLine);
                }
            }

            System.out.println("\nГотово! Результат збережено у: " + resultFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}