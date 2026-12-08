//Patrick Rofail 2676129

import org.example.*;
import org.example.util.Util;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Util Tests
    @Test
    @DisplayName("Util.toTitleCase formats multi-word strings properly")
    void testToTitleCase() {
        assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
        assertEquals("Computer Science And Math", Util.toTitleCase("COMPUTER SCIENCE AND MATH"));
        assertEquals("", Util.toTitleCase(""));
        assertNull(Util.toTitleCase(null));
    }

    // Address Tests
    @Test
    @DisplayName("Address validates CDCDCD postal codes and resets invalid ones to null")
    void testAddressValidation() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
        assertTrue(Address.isPostalCodeValid("h1a2b3"));
        assertFalse(Address.isPostalCodeValid("123456"));
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid(null));

        Address valid = new Address(10, "Oak Ave", "Laval", Address.Province.QC, "h7n1x2");
        assertEquals("H7N1X2", valid.getPostalCode());

        Address invalid = new Address(10, "Oak Ave", "Laval", Address.Province.QC, "INVALID");
        assertNull(invalid.getStreet());
        assertNull(invalid.getPostalCode());
        assertEquals(0, invalid.getStreetNo());
    }

    // Department Tests
    @Test
    @DisplayName("Department validates names and formats to Title Case")
    void testDepartmentValidation() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertFalse(Department.isDepartmentNameValid("CS101"));
        assertFalse(Department.isDepartmentNameValid(""));

        Department validDept = new Department("software engineering");
        assertEquals("Software Engineering", validDept.getDepartmentName());
        assertNotNull(validDept.getDepartmentId());

        Department invalidDept = new Department("Math 101!");
        assertNull(invalidDept.getDepartmentId());
        assertNull(invalidDept.getDepartmentName());
    }

    // Assignment Tests
    @Test
    @DisplayName("Assignment calculates averages and generates scores in [0, 100]")
    void testAssignmentScoresAndAvg() {
        Assignment a = new Assignment("Quiz 1", 20.0);
        assertEquals(0.0, a.calcAssignmentAvg());

        a.getScores().add(80);
        a.getScores().add(90);
        a.getScores().add(null);
        assertEquals(85.0, a.calcAssignmentAvg(), 0.001);

        a.generateRandomScore();
        for (Integer score : a.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }

    // Student & Course Tests
    @Test
    @DisplayName("Student registration, duplicate prevention, dropCourse, and weighted averages")
    void testStudentAndCourseFlow() {
        Department dept = new Department("computer science");
        Address addr = new Address(1, "Rue Principale", "Laval", Address.Province.QC, "H7N1A1");
        Student s1 = new Student("alice smith", Student.Gender.FEMALE, addr, dept);
        Student s2 = new Student("bob jones", Student.Gender.MALE, addr, dept);

        Course course = new Course("data structures", 3.0, dept);
        course.addAssignment("Midterm", 40.0);
        course.addAssignment("Final", 60.0);
        assertTrue(course.isAssignmentWeightValid());

        // Registration & duplicate check
        assertTrue(s1.registerCourse(course));
        assertFalse(s1.registerCourse(course)); // already registered
        assertTrue(course.registerStudent(s2));
        assertEquals(2, course.getRegisteredStudents().size());

        // Set known scores to verify weighted average calculation
        course.getAssignments().get(0).getScores().set(0, 80); // 80 * 0.4 = 32
        course.getAssignments().get(1).getScores().set(0, 90); // 90 * 0.6 = 54 -> 86
        course.getAssignments().get(0).getScores().set(1, 70); // 70 * 0.4 = 28
        course.getAssignments().get(1).getScores().set(1, 80); // 80 * 0.6 = 48 -> 76

        int[] averages = course.calcStudentsAverage();
        assertArrayEquals(new int[]{86, 76}, averages);

        // Drop course check
        assertTrue(s1.dropCourse(course));
        assertFalse(s1.dropCourse(course)); // already dropped
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());
    }
}