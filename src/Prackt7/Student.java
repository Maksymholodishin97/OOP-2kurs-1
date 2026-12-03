package Prackt7;

import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<String> subjects = new ArrayList<>();
    private ArrayList<Integer> grades = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getSubjects() {
        return subjects;
    }

    public ArrayList<Integer> getGrades() {
        return grades;
    }

    public void addGrade(String subject, int grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Помилка: оцінка має бути в межах 0–100.");
            return;
        }
        subjects.add(subject);
        grades.add(grade);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    public boolean hasFailedExam() {
        for (int g : grades) {
            if (g < 60) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s | Оцінки: %s | Середній бал: %.2f", name, grades, getAverageGrade());
    }
}
