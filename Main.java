package studentgradesystem;

import studentgradesystem.Student;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        Student[] students = new Student[numStudents];

        // Input student data
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\n--- Enter details for Student " + (i + 1) + " ---");
            System.out.print("Name: ");
            scanner.nextLine(); // consume newline
            String name = scanner.nextLine();
            System.out.print("Student ID: ");
            String studentId = scanner.nextLine();

            System.out.print("Enter number of subjects: ");
            int numSubjects = scanner.nextInt();
            double[] grades = new double[numSubjects];

            for (int j = 0; j < numSubjects; j++) {
                System.out.print("Enter grade for subject " + (j + 1) + ": ");
                grades[j] = scanner.nextDouble();
            }

            students[i] = new Student(name, studentId, grades);
        }

        // Display student results
        double totalAverage = 0;
        for (Student s : students) {
            s.displayStudentInfo();
            totalAverage += s.calculateAverage();
        }

        // Calculate class average
        double classAverage = totalAverage / numStudents;
        System.out.println("\n===============================");
        System.out.println("Class Average: " + classAverage);
        System.out.println("===============================");

        scanner.close();
    }
}
