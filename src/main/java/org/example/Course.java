package org.example;
//Patrick Rofail 2676129

import lombok.*;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {

    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Double> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null) ? department.getDepartmentId() : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the sum of weights of all assignments equals 100%
     */
    public boolean isAssignmentWeightValid() {
        double totalWeight = 0.0;
        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }
        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    /**
     * Adds a student to the course, appends a null score to every assignment, and adds null to finalScores
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * Calculates the weighted average score for each registered student
     */
    public int[] calcStudentsAverage() {
        int numStudents = registeredStudents.size();
        int[] averages = new int[numStudents];

        for (int i = 0; i < numStudents; i++) {
            double weightedSum = 0.0;
            for (Assignment assignment : assignments) {
                if (i < assignment.getScores().size() && assignment.getScores().get(i) != null) {
                    weightedSum += assignment.getScores().get(i) * (assignment.getWeight() / 100.0);
                }
            }
            averages[i] = (int) Math.round(weightedSum);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course and initializes score slots for registered students
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * Generates random scores for every assignment and updates finalScores for every student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        finalScores.clear();
        for (int avg : averages) {
            finalScores.add((double) avg);
        }
    }

    /**
     * Displays the course scores in a formatted table with assignment averages and student final scores
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);

        System.out.printf("%-25s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        int[] studentAverages = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            Student student = registeredStudents.get(i);
            System.out.printf("%-25s", student.getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = (i < assignment.getScores().size()) ? assignment.getScores().get(i) : null;
                System.out.printf("%15s", score != null ? score : "N/A");
            }

            System.out.printf("%15d%n", studentAverages[i]);
        }

        System.out.printf("%-25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * Simple string representation of the course
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%.1f credits, %s)", courseId, courseName, credits, deptName);
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";

        String studentsStr = "[";
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr += registeredStudents.get(i).toSimplifiedString();
            if (i < registeredStudents.size() - 1) {
                studentsStr += ", ";
            }
        }
        studentsStr += "]";

        return String.format(
                "Course [ID=%s, Name=%s, Credits=%.1f, Department=%s, Assignments=%s, RegisteredStudents=%s, AssignmentWeightValid=%b]",
                courseId, courseName, credits, deptName, assignments, studentsStr, isAssignmentWeightValid()
        );
    }
}