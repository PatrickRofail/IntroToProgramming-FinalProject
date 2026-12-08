package org.example;
// Patrick Rofail 2676129

import lombok.*;
import org.example.util.Util;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Student {

    public enum Gender {
        MALE, FEMALE
    }

    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Registers a course for this student, adds the student to the course, and appends a null score slot to each assignment in the course
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        course.getFinalScores().add(null);

        return true;
    }

    /**
     * Drops a course for this student and removes their entry and score slots from the course
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);

        int studentIndex = course.getRegisteredStudents().indexOf(this);
        if (studentIndex != -1) {
            course.getRegisteredStudents().remove(studentIndex);
            if (studentIndex < course.getFinalScores().size()) {
                course.getFinalScores().remove(studentIndex);
            }
            for (Assignment assignment : course.getAssignments()) {
                if (studentIndex < assignment.getScores().size()) {
                    assignment.getScores().remove(studentIndex);
                }
            }
        }

        return true;
    }

    /**
     * Simple string representation used inside Course.toString()
     */
    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%s)", studentId, studentName, deptName);
    }

    @Override
    public String toString() {
        String coursesStr = "[";
        for (int i = 0; i < registeredCourses.size(); i++) {
            Course c = registeredCourses.get(i);
            String cDept = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : "N/A";
            coursesStr += String.format("{%s, %s, %s}", c.getCourseId(), c.getCourseName(), cDept);
            if (i < registeredCourses.size() - 1) {
                coursesStr += ", ";
            }
        }
        coursesStr += "]";

        return String.format(
                "Student [ID=%s, Name=%s, Gender=%s, Address=%s, Department=%s, RegisteredCourses=%s]",
                studentId, studentName, gender, address, department, coursesStr
        );
    }
}