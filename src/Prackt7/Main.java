package Prackt7;

public class Main {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();

        gradeBook.addStudent(new Student("Андрій Коваль"));
        gradeBook.addStudent(new Student("Олена Мельник"));
        gradeBook.addStudent(new Student("Максим Бондар"));
        gradeBook.addStudent(new Student("Ірина Ткачук"));

        gradeBook.addGrade("Андрій Коваль", "ООП", 85);
        gradeBook.addGrade("Андрій Коваль", "Математика", 78);

        gradeBook.addGrade("Олена Мельник", "ООП", 95);
        gradeBook.addGrade("Олена Мельник", "Математика", 92);

        gradeBook.addGrade("Максим Бондар", "ООП", 52);
        gradeBook.addGrade("Максим Бондар", "Математика", 68);

        gradeBook.addGrade("Ірина Ткачук", "ООП", 45);
        gradeBook.addGrade("Ірина Ткачук", "Математика", 58);

        double avg = gradeBook.calculateAverage("Олена Мельник");
        System.out.printf("Середній бал Олени Мельник: %.2f%n%n", avg);

        gradeBook.printFailedStudents();

        System.out.println();

        gradeBook.printSortedByAverage();
    }
}