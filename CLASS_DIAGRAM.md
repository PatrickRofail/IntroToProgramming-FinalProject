# Class Diagram

```mermaid
classDiagram
    class Util {
        +toTitleCase(String str)$ String
    }
    class Address {
        -int streetNo
        -String street
        -String city
        -Province province
        -String postalCode
        +isPostalCodeValid(String postalCode)$ boolean
    }
    class Department {
        -String departmentId
        -String departmentName
        -int nextId$+isDepartmentNameValid(String departmentName)$ boolean
    }
    class Assignment {
        -String assignmentId
        -String assignmentName
        -double weight
        -List~Integer~ scores
        -int nextId$
        +calcAssignmentAvg() double
        +generateRandomScore() void
    }
    class Student {
        -String studentId
        -String studentName
        -Gender gender
        -Address address
        -Department department
        -List~Course~ registeredCourses
        -int nextId$
        +registerCourse(Course course) boolean
        +dropCourse(Course course) boolean
        +toSimplifiedString() String
    }
    class Course {
        -String courseId
        -String courseName
        -double credits
        -Department department
        -List~Assignment~ assignments
        -List~Student~ registeredStudents
        -List~Double~ finalScores
        -int nextId$
        +isAssignmentWeightValid() boolean
        +registerStudent(Student student) boolean
        +calcStudentsAverage() int[]
        +addAssignment(String assignmentName, double weight) boolean
        +generateScores() void
        +displayScores() void
        +toSimplifiedString() String
    }

    Student --> Address
    Student --> Department
    Student "0..*" -- "0..*" Course
    Course --> Department
    Course "1" *-- "0..*" Assignment