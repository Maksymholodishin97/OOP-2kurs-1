package Prackt7;

import java.util.ArrayList;
import java.util.Comparator;

public class GradeBook {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    private Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public void addGrade(String studentName, String subject, int grade) {
        Student s = findStudent(studentName);
        if (s == null) {
            System.out.println("Студента " + studentName + " не знайдено.");
            return;
        }
        s.addGrade(subject, grade);
    }

    public double calculateAverage(String studentName) {
        Student s = findStudent(studentName);
        if (s == null) {
            System.out.println("Студента " + studentName + " не знайдено.");
            return 0.0;
        }
        return s.getAverageGrade();
    }

    public void printFailedStudents() {
        System.out.println("--- Студенти, які не склали екзамен (оцінка < 60) ---");
        boolean found = false;
        for (Student s : students) {
            if (s.hasFailedExam()) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Усі студенти склали екзамени.");
        }
    }

    public void printSortedByAverage() {
        System.out.println("--- Рейтинг студентів за середнім балом ---");
        // Копіюємо список, щоб не змінювати початковий порядок
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::getAverageGrade).reversed());

        for (Student s : sorted) {
            System.out.println(s);
        }
    }
}
