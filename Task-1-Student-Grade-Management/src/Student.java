
import java.util.HashMap;
import java.util.Map;

public class Student {

    private String id;
    private String name;
    private HashMap<String, Integer> grades;

    // Constructor
    public Student(String id, String name) {
        setId(id);
        setName(name);
        grades = new HashMap<>();
    }

    // Setters with validation
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public HashMap<String, Integer> getGrades() {
        return new HashMap<>(grades);
    }

    // Add or update subject marks
    public void addGrade(String subject, int marks) {

        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }

        grades.put(subject.trim(), marks);
    }

    // Calculate average marks
    public double getAverageMarks() {

        if (grades.isEmpty()) {
            return Double.NaN;
        }

        int total = 0;

        for (int marks : grades.values()) {
            total += marks;
        }

        return (double) total / grades.size();
    }

    // Convert marks into GPA points
    private double convertToGradePoint(int marks) {

        if (marks >= 90) return 4.0;
        if (marks >= 80) return 3.0;
        if (marks >= 70) return 2.0;
        if (marks >= 60) return 1.0;

        return 0.0;
    }

    // Calculate cumulative GPA
    public double calculateGPA() {

        if (grades.isEmpty()) {
            return Double.NaN;
        }

        double totalPoints = 0;

        for (int marks : grades.values()) {
            totalPoints += convertToGradePoint(marks);
        }

        return totalPoints / grades.size();
    }
}

  
