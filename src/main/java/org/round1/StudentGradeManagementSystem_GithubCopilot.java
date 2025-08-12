package org.round1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentGradeManagementSystem_GithubCopilot {
    private static class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    private List<Student> students = new ArrayList<>();

    public void addStudent(String name, double grade) {
        students.add(new Student(name, grade));
    }

    public double getAverage() {
        if (students.isEmpty()) return 0;
        double sum = 0;
        for (Student s : students) sum += s.grade;
        return sum / students.size();
    }

    public Student getHighest() {
        return students.stream().max(Comparator.comparingDouble(s -> s.grade)).orElse(null);
    }

    public Student getLowest() {
        return students.stream().min(Comparator.comparingDouble(s -> s.grade)).orElse(null);
    }

    public List<Student> getStudentsNeedingImprovement() {
        double avg = getAverage();
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.grade < avg) result.add(s);
        }
        return result;
    }

    public static void main(String[] args) {
        long startTime = System.nanoTime();
        StudentGradeManagementSystem_GithubCopilot graderGithubCopilotStudentGradeManagementSystemGithubCopilot = new StudentGradeManagementSystem_GithubCopilot();
        graderGithubCopilotStudentGradeManagementSystemGithubCopilot.addStudent("Alice", 85);
        graderGithubCopilotStudentGradeManagementSystemGithubCopilot.addStudent("Bob", 72);
        graderGithubCopilotStudentGradeManagementSystemGithubCopilot.addStudent("Charlie", 90);
        graderGithubCopilotStudentGradeManagementSystemGithubCopilot.addStudent("Diana", 60);

        System.out.printf("Class average: %.2f\n", graderGithubCopilotStudentGradeManagementSystemGithubCopilot.getAverage());
        Student highest = graderGithubCopilotStudentGradeManagementSystemGithubCopilot.getHighest();
        Student lowest = graderGithubCopilotStudentGradeManagementSystemGithubCopilot.getLowest();
        System.out.println("Highest grade: " + highest.name + " (" + highest.grade + ")");
        System.out.println("Lowest grade: " + lowest.name + " (" + lowest.grade + ")");

        System.out.println("Students needing improvement:");
        for (Student s : graderGithubCopilotStudentGradeManagementSystemGithubCopilot.getStudentsNeedingImprovement()) {
            System.out.println(s.name + " (" + s.grade + ")");
        }

        long endTime = System.nanoTime();

        long duration = (endTime - startTime) / 1_000_000; // ms
        System.out.println("Execution time =  : " + duration + " ms");
        Runtime runtime = Runtime.getRuntime();
        long memoryUsed = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        System.out.println("Memory used = " + memoryUsed + " KB");
    }
}

