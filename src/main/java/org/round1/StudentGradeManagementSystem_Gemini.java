package  org.round1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple program to manage student grades, calculate class statistics,
 * and identify students who are below the class average.
 */
public class StudentGradeManagementSystem_Gemini {

    public static void main(String[] args) {
        long startTime = System.nanoTime();
        // 1. Create a grade tracker for a class
        // A HashMap is used to store student names (String) and their grades (Integer).
        Map<String, Integer> studentGrades = new HashMap<>();
        studentGrades.put("Aryan", 88);
        studentGrades.put("Bhavna", 92);
        studentGrades.put("Chetan", 76);
        studentGrades.put("Diya", 68);

        System.out.println("## 🎓 Student Grade Roster");
        System.out.println("--------------------------");
        // Display all the students and their grades from the map
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("--------------------------\n");

        // --- Calculations ---
        if (studentGrades.isEmpty()) {
            System.out.println("The grade book is empty. Cannot perform calculations.");
            return; // Exit if there are no students
        }

        int totalStudents = studentGrades.size();
        int sumOfGrades = 0;
        int highestGrade = Integer.MIN_VALUE; // Start with the lowest possible value
        int lowestGrade = Integer.MAX_VALUE;  // Start with the highest possible value
        String topStudent = "";
        String lowestScoringStudent = "";

        // Iterate through the map to calculate sum, find highest, and find lowest grade
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            String studentName = entry.getKey();
            int grade = entry.getValue();

            // Add to the sum for the average calculation
            sumOfGrades += grade;

            // Check for the highest grade
            if (grade > highestGrade) {
                highestGrade = grade;
                topStudent = studentName;
            }

            // Check for the lowest grade
            if (grade < lowestGrade) {
                lowestGrade = grade;
                lowestScoringStudent = studentName;
            }
        }

        // 2. Calculate class average
        double classAverage = (double) sumOfGrades / totalStudents;

        // 3. Find students who need improvement (score below average)
        ArrayList<String> studentsNeedingImprovement = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            if (entry.getValue() < classAverage) {
                studentsNeedingImprovement.add(entry.getKey());
            }
        }

        // --- Display Results ---
        System.out.println("## 📊 Class Statistics");
        System.out.println("--------------------------");
        System.out.printf("Class Average Grade: %.2f\n", classAverage);
        System.out.println("Highest Grade: " + highestGrade + " (Achieved by " + topStudent + " 🏆)");
        System.out.println("Lowest Grade: " + lowestGrade + " (Achieved by " + lowestScoringStudent + ")");
        System.out.println("--------------------------\n");

        System.out.println("## 📉 Students Needing Improvement (Below Average)");
        System.out.println("--------------------------");
        if (studentsNeedingImprovement.isEmpty()) {
            System.out.println("Excellent! All students are performing at or above the average.");
        } else {
            for (String student : studentsNeedingImprovement) {
                System.out.println("- " + student + " (Grade: " + studentGrades.get(student) + ")");
            }
        }
        System.out.println("--------------------------");

        long endTime = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long memoryUsed = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        long duration = (endTime - startTime) / 1_000_000; // ms
        System.out.println("Execution time =  : " + duration + " ms");
        System.out.println("Memory used = " + memoryUsed + " KB");
    }
}