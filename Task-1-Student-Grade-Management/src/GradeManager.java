
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class GradeManager {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Find student using ID
    private static Student findStudent(String id) {

        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    // Read a valid integer
    private static int readInteger(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Add a new student
    private static void addStudent() {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        try {
            students.add(new Student(id, name));
            System.out.println("Student registered successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Record subject marks
    private static void recordMarks() {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter Subject Name: ");
        String subject = scanner.nextLine().trim();

        int marks = readInteger("Enter Marks (0-100): ");

        try {
            student.addGrade(subject, marks);
            System.out.println("Marks recorded successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Generate individual report card
    private static void generateReport() {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n================================");
        System.out.println("       STUDENT REPORT CARD");
        System.out.println("================================");

        System.out.println("Student ID   : " + student.getId());
        System.out.println("Student Name : " + student.getName());

        System.out.println("--------------------------------");
        System.out.printf("%-20s %s%n", "SUBJECT", "MARKS");
        System.out.println("--------------------------------");

        if (student.getGrades().isEmpty()) {
            System.out.println("No marks recorded yet.");
        } else {

            for (var entry : student.getGrades().entrySet()) {
                System.out.printf(
                    "%-20s %d%n",
                    entry.getKey(),
                    entry.getValue()
                );
            }

            System.out.println("--------------------------------");

            System.out.printf(
                "Average Marks : %.2f%n",
                student.getAverageMarks()
            );

            System.out.printf(
                "Cumulative GPA: %.2f / 4.00%n",
                student.calculateGPA()
            );
        }

        System.out.println("================================");
    }

    // Calculate class average and median
    private static void calculateStatistics() {

        ArrayList<Double> gpas = new ArrayList<>();

        for (Student student : students) {

            double gpa = student.calculateGPA();

            if (!Double.isNaN(gpa)) {
                gpas.add(gpa);
            }
        }

        if (gpas.isEmpty()) {
            System.out.println("No grades available for calculation.");
            return;
        }

        double total = 0;

        for (double gpa : gpas) {
            total += gpa;
        }

        double average = total / gpas.size();

        gpas.sort(Comparator.naturalOrder());

        int n = gpas.size();
        double median;

        if (n % 2 == 0) {
            median = (gpas.get(n / 2 - 1)
                    + gpas.get(n / 2)) / 2.0;
        } else {
            median = gpas.get(n / 2);
        }

        System.out.println("\n======= CLASS STATISTICS =======");

        System.out.printf("Students with grades: %d%n", n);
        System.out.printf("Class Average GPA : %.2f%n", average);
        System.out.printf("Class Median GPA  : %.2f%n", median);

        System.out.println("================================");
    }

    // Display all students
    private static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n=========== STUDENT LIST ===========");

        System.out.printf(
            "%-12s %-20s %-12s %-10s%n",
            "ID", "NAME", "AVG MARKS", "GPA"
        );

        System.out.println("------------------------------------");

        for (Student student : students) {

            double average = student.getAverageMarks();
            double gpa = student.calculateGPA();

            String averageText = Double.isNaN(average)
                    ? "N/A" : String.format("%.2f", average);

            String gpaText = Double.isNaN(gpa)
                    ? "N/A" : String.format("%.2f", gpa);

            System.out.printf(
                "%-12s %-20s %-12s %-10s%n",
                student.getId(),
                student.getName(),
                averageText,
                gpaText
            );
        }

        System.out.println("====================================");
    }

    // Import student records from CSV file
    private static void importStudentsFromCSV() {

        String fileName = "sample_student_grades.csv";
        int importedCount = 0;

        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            // Skip the CSV header
            br.readLine();

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                // Check number of columns
                if (data.length != 6) {
                    System.out.println("Skipping invalid CSV row.");
                    continue;
                }

                try {

                    String id = data[0].trim();
                    String name = data[1].trim();

                    // Prevent duplicate student IDs
                    if (findStudent(id) != null) {
                        System.out.println(
                            "Duplicate student ID skipped: " + id
                        );
                        continue;
                    }

                    Student student = new Student(id, name);

                    student.addGrade(
                        "Math", Integer.parseInt(data[2].trim())
                    );

                    student.addGrade(
                        "Science", Integer.parseInt(data[3].trim())
                    );

                    student.addGrade(
                        "English", Integer.parseInt(data[4].trim())
                    );

                    student.addGrade(
                        "Computer", Integer.parseInt(data[5].trim())
                    );

                    students.add(student);
                    importedCount++;

                } catch (IllegalArgumentException e) {

                    System.out.println(
                        "Invalid student record skipped: " + e.getMessage()
                    );
                }
            }

            System.out.println("\nCSV data imported successfully!");
            System.out.println(
                "Total students imported: " + importedCount
            );

        } catch (IOException e) {

            System.out.println(
                "Error reading CSV file: " + e.getMessage()
            );
        }
    }

    // Main menu
    public static void main(String[] args) {

        // Automatically import CSV data
        importStudentsFromCSV();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Generate Student Report Card");
            System.out.println("4. Calculate Class Average & Median");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.println("================================");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    recordMarks();
                    break;

                case 3:
                    generateReport();
                    break;

                case 4:
                    calculateStatistics();
                    break;

                case 5:
                    displayAllStudents();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using the system!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}

