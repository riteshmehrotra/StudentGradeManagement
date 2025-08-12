package  org.round1;
import java.util.Scanner;

public class StudentGradeManagementSystem_GPT {

    public static void main(String[] args) {
        long startTime = System.nanoTime();
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get number of students
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String[] studentNames = new String[numStudents];
        double[] studentGrades = new double[numStudents];

        // Step 2: Input student names and grades
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            System.out.print("Enter grade for " + studentNames[i] + ": ");
            studentGrades[i] = scanner.nextDouble();
            scanner.nextLine(); // consume newline
        }

        // Step 3: Calculate average, highest, and lowest grades
        double sum = 0;
        double highest = studentGrades[0];
        double lowest = studentGrades[0];
        int highestIndex = 0, lowestIndex = 0;

        for (int i = 0; i < numStudents; i++) {
            sum += studentGrades[i];
            if (studentGrades[i] > highest) {
                highest = studentGrades[i];
                highestIndex = i;
            }
            if (studentGrades[i] < lowest) {
                lowest = studentGrades[i];
                lowestIndex = i;
            }
        }

        double average = sum / numStudents;

        // Step 4: Display results
        System.out.println("\n===== Class Report =====");
        System.out.println("Class Average: " + average);
        System.out.println("Highest Grade: " + highest + " (" + studentNames[highestIndex] + ")");
        System.out.println("Lowest Grade: " + lowest + " (" + studentNames[lowestIndex] + ")");

        // Step 5: Find students below average
        System.out.println("\nStudents who need improvement (below average):");
        boolean found = false;
        for (int i = 0; i < numStudents; i++) {
            if (studentGrades[i] < average) {
                System.out.println(studentNames[i] + " - " + studentGrades[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("None. Everyone is above or at average!");
        }

        scanner.close();
        long endTime = System.nanoTime();

        long duration = (endTime - startTime) / 1_000_000; // ms
        Runtime runtime = Runtime.getRuntime();
        long memoryUsed = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        System.out.println("Execution time =  : " + duration + " ms");
        System.out.println("Memory used = " + memoryUsed + " KB");
    }
}
