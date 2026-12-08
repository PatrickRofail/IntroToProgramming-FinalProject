package org.example;
//Patrick Rofail 2676129

public class Main {
    static void main() {
        // 1. Test Title Case conversion
        Department csDept = new Department("computer science and math");

        // 2. Test valid postal code normalization
        Address addr1 = new Address(123, "Main St", "Montreal", Address.Province.QC, "h1a2b3");
        Address addr2 = new Address(456, "King St", "Toronto", Address.Province.ON, "m5v2t6");

        // 3. Create Students
        Student s1 = new Student("patrick rofail", Student.Gender.MALE, addr1, csDept);
        Student s2 = new Student("lucas bennett", Student.Gender.MALE, addr2, csDept);
        Student s3 = new Student("cristiano ronaldo", Student.Gender.FEMALE, addr1, csDept);

        // 4. Create Course & Assignments (total weight = 100%)
        Course prog1 = new Course("programming 1", 3.0, csDept);
        prog1.addAssignment("Assignment01", 10);
        prog1.addAssignment("Assignment02", 10);
        prog1.addAssignment("Assignment03", 10);
        prog1.addAssignment("Exam01", 35);
        prog1.addAssignment("Exam02", 35);

        // 5. Register Students
        s1.registerCourse(prog1);
        s2.registerCourse(prog1);
        s3.registerCourse(prog1);

        // 6. Generate Scores and Display Table
        prog1.generateScores();
        prog1.displayScores();

        System.out.println("\n Course Details ");
        System.out.println(prog1);
    }
}