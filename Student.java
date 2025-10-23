12package studentgradesystem;

public class Student {


    private String name;
    private String studentId;
    private double[] grades;

    public Student(String name, String studentId, double[] grades) {
        this.name = name;
        this.studentId = studentId;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public double[] getGrades() {
        return grades;
    }

    // Calculate average grade
    public double calculateAverage() {
        double total = 0;
        for (double grade : grades) {
            total += grade;
        }
        return total / grades.length;
    }

    // Check pass or fail (pass if average >= 40)
    public boolean hasPassed() {
        return calculateAverage() >= 40;
    }

    // Display all grades
    public void displayGrades() {
        System.out.print("Grades: ");
        for (double grade : grades) {
            System.out.print(grade + " ");
        }
        System.out.println();
    }

    // Display student info
    public void displayStudentInfo() {
        System.out.println("\n--- Student Info ---");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        displayGrades();
        System.out.println("Average Grade: " + calculateAverage());
        System.out.println("Result: " + (hasPassed() ? "Passed ✅" : "Failed ❌"));
    }
}
