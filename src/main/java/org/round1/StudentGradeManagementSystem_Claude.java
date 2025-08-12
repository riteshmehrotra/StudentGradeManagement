package org.round1;

import java.util.*;

// Student class to represent individual students
class Student {
    private String name;
    private int studentId;
    private double grade;

    public Student(String name, int studentId, double grade) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
    }

    // Getters
    public String getName() { return name; }
    public int getStudentId() { return studentId; }
    public double getGrade() { return grade; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setGrade(double grade) { this.grade = grade; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Grade: %.2f", studentId, name, grade);
    }
}

// Main Grade Management System class
class GradeManager {
    private List<Student> students;
    private String className;

    public GradeManager(String className) {
        this.className = className;
        this.students = new ArrayList<>();
    }

    // Add a student to the class
    public void addStudent(String name, int studentId, double grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
            return;
        }
        students.add(new Student(name, studentId, grade));
        System.out.println("Student added successfully: " + name);
    }

    // Remove a student by ID
    public boolean removeStudent(int studentId) {
        return students.removeIf(student -> student.getStudentId() == studentId);
    }

    // Update a student's grade
    public boolean updateGrade(int studentId, double newGrade) {
        if (newGrade < 0 || newGrade > 100) {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
            return false;
        }

        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                student.setGrade(newGrade);
                return true;
            }
        }
        return false;
    }

    // Calculate class average
    public double calculateClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }

        double sum = 0;
        for (Student student : students) {
            sum += student.getGrade();
        }
        return sum / students.size();
    }

    // Find highest grade
    public Student getHighestGrade() {
        if (students.isEmpty()) {
            return null;
        }

        Student highest = students.get(0);
        for (Student student : students) {
            if (student.getGrade() > highest.getGrade()) {
                highest = student;
            }
        }
        return highest;
    }

    // Find lowest grade
    public Student getLowestGrade() {
        if (students.isEmpty()) {
            return null;
        }

        Student lowest = students.get(0);
        for (Student student : students) {
            if (student.getGrade() < lowest.getGrade()) {
                lowest = student;
            }
        }
        return lowest;
    }

    // Find students who need improvement (below average)
    public List<Student> getStudentsNeedingImprovement() {
        double average = calculateClassAverage();
        List<Student> needImprovement = new ArrayList<>();

        for (Student student : students) {
            if (student.getGrade() < average) {
                needImprovement.add(student);
            }
        }
        return needImprovement;
    }

    // Get students by grade range
    public List<Student> getStudentsByGradeRange(double minGrade, double maxGrade) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getGrade() >= minGrade && student.getGrade() <= maxGrade) {
                result.add(student);
            }
        }
        return result;
    }

    // Display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the class.");
            return;
        }

        System.out.println("\n=== " + className + " - All Students ===");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Display class statistics
    public void displayClassStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students to analyze.");
            return;
        }

        System.out.println("\n=== " + className + " - Class Statistics ===");
        System.out.printf("Total Students: %d%n", students.size());
        System.out.printf("Class Average: %.2f%n", calculateClassAverage());

        Student highest = getHighestGrade();
        Student lowest = getLowestGrade();

        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);

        List<Student> needImprovement = getStudentsNeedingImprovement();
        System.out.println("\nStudents needing improvement (below average): " + needImprovement.size());

        if (!needImprovement.isEmpty()) {
            System.out.println("Students below average:");
            for (Student student : needImprovement) {
                System.out.println("  " + student);
            }
        }
    }

    // Get grade distribution
    public void displayGradeDistribution() {
        if (students.isEmpty()) {
            System.out.println("No students to analyze.");
            return;
        }

        int[] gradeBrackets = new int[5]; // A, B, C, D, F

        for (Student student : students) {
            double grade = student.getGrade();
            if (grade >= 90) gradeBrackets[0]++;      // A
            else if (grade >= 80) gradeBrackets[1]++; // B
            else if (grade >= 70) gradeBrackets[2]++; // C
            else if (grade >= 60) gradeBrackets[3]++; // D
            else gradeBrackets[4]++;                  // F
        }

        System.out.println("\n=== Grade Distribution ===");
        System.out.println("A (90-100): " + gradeBrackets[0] + " students");
        System.out.println("B (80-89):  " + gradeBrackets[1] + " students");
        System.out.println("C (70-79):  " + gradeBrackets[2] + " students");
        System.out.println("D (60-69):  " + gradeBrackets[3] + " students");
        System.out.println("F (0-59):   " + gradeBrackets[4] + " students");
    }
}

// Main class with demonstration
public class StudentGradeManagementSystem_Claude {
    public static void main(String[] args) {
        long startTime = System.nanoTime();
        Scanner scanner = new Scanner(System.in);
        GradeManager gradeManager = new GradeManager("Computer Science 101");

        // Add sample data
        System.out.println("=== Student Grade Management System ===");
        System.out.println("Adding sample students...\n");

        gradeManager.addStudent("Alice Johnson", 1001, 92.5);
        gradeManager.addStudent("Bob Smith", 1002, 78.0);
        gradeManager.addStudent("Charlie Brown", 1003, 85.5);
        gradeManager.addStudent("Diana Prince", 1004, 96.0);
        gradeManager.addStudent("Eve Wilson", 1005, 67.5);
        gradeManager.addStudent("Frank Miller", 1006, 89.0);
        gradeManager.addStudent("Grace Lee", 1007, 74.5);
        gradeManager.addStudent("Henry Ford", 1008, 82.0);

        // Interactive menu
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Display all students");
            System.out.println("2. Display class statistics");
            System.out.println("3. Display grade distribution");
            System.out.println("4. Add new student");
            System.out.println("5. Update student grade");
            System.out.println("6. Remove student");
            System.out.println("7. Find students in grade range");
            System.out.println("8. Exit");
            System.out.print("Choose an option (1-8): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    gradeManager.displayAllStudents();
                    break;

                case 2:
                    gradeManager.displayClassStatistics();
                    break;

                case 3:
                    gradeManager.displayGradeDistribution();
                    break;

                case 4:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter grade (0-100): ");
                    double grade = scanner.nextDouble();
                    gradeManager.addStudent(name, id, grade);
                    break;

                case 5:
                    System.out.print("Enter student ID to update: ");
                    int updateId = scanner.nextInt();
                    System.out.print("Enter new grade (0-100): ");
                    double newGrade = scanner.nextDouble();
                    if (gradeManager.updateGrade(updateId, newGrade)) {
                        System.out.println("Grade updated successfully!");
                    } else {
                        System.out.println("Student not found or invalid grade.");
                    }
                    break;

                case 6:
                    System.out.print("Enter student ID to remove: ");
                    int removeId = scanner.nextInt();
                    if (gradeManager.removeStudent(removeId)) {
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter minimum grade: ");
                    double minGrade = scanner.nextDouble();
                    System.out.print("Enter maximum grade: ");
                    double maxGrade = scanner.nextDouble();
                    List<Student> rangeStudents = gradeManager.getStudentsByGradeRange(minGrade, maxGrade);

                    System.out.println("\nStudents in grade range " + minGrade + " - " + maxGrade + ":");
                    if (rangeStudents.isEmpty()) {
                        System.out.println("No students found in this range.");
                    } else {
                        for (Student student : rangeStudents) {
                            System.out.println(student);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using the Student Grade Management System!");
                    scanner.close();
                    long endTime = System.nanoTime();
                    long duration = (endTime - startTime) / 1_000_000; // ms
                    Runtime runtime = Runtime.getRuntime();
                    long memoryUsed = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
                    System.out.println("Execution time =  : " + duration + " ms");
                    System.out.println("Memory used = " + memoryUsed + " KB");
                    return;

                default:
                    System.out.println("Invalid option. Please choose 1-8.");
            }
        }


    }
}