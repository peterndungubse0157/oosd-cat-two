// =============================
// ABSTRACT CLASS (Abstraction)
// =============================
abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    // Abstract method (must be implemented by subclass)
    public abstract void displayDetails();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

// =============================
// COURSE CLASS
// =============================
class Course {
    private String courseName;
    private String courseCode;

    public Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    // Getters and Setters (Encapsulation)
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void displayCourse() {
        System.out.println("Course: " + courseName + " (" + courseCode + ")");
    }
}

// =============================
// STUDENT CLASS (Inheritance)
// =============================
class Student extends Person {

    private int studentId;
    private int marks;
    private Course course;

    public Student(int studentId, String name, int marks, Course course) {
        super(name);
        this.studentId = studentId;
        this.marks = marks;
        this.course = course;
    }

    // Encapsulation (Private fields + Getters/Setters)
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100)
            this.marks = marks;
        else
            System.out.println("Invalid marks! Must be between 0 and 100.");
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    // Grade Calculation
    public String calculateGrade() {
        if (marks >= 70) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "Fail";
    }

    // Polymorphism (Method Overriding)
    @Override
    public void displayDetails() {
        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        course.displayCourse();
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}

// =============================
// MAIN APPLICATION CLASS
// =============================
public class StudentManagementSystem {

    public static void main(String[] args) {

        // Creating Course Object
        Course course1 = new Course("Object Oriented Programming", "OOP101");

        // Creating Student Object
        Student student1 = new Student(1001, "peter ndungu", 78, course1);

        // Displaying Student Details
        student1.displayDetails();
    }
}
