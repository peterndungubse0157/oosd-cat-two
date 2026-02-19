# oosd-cat-two
# STUDENT MANAGEMENT SYSTEM  
Design and Implementation of a Simple Object-Oriented Student Management System

---

## 1. Introduction

This project presents the design and implementation of a simple Student Management System developed using Java. The system applies Object-Oriented Programming (OOP) principles to model real-world student data and operations.

The purpose of this project is to demonstrate understanding of core OOP concepts including encapsulation, inheritance, polymorphism, and abstraction.

---

## 2. Objectives

The main objectives of this project are:

- To design classes using object-oriented principles
- To create and manage student objects
- To store and display student information
- To calculate student grades based on marks
- To demonstrate proper OOP implementation

---

## 3. System Description

The Student Management System is a console-based application that allows the creation of student records. Each student has:

- Student ID
- Student Name
- Course Name
- Course Code
- Marks
- Calculated Grade

The system automatically calculates the grade based on the marks entered.

---

## 4. Object-Oriented Concepts Demonstrated

### 4.1 Encapsulation
- All class attributes are declared private.
- Public getter and setter methods are used to access and modify data.
- Validation is included where necessary (e.g., marks range).

### 4.2 Inheritance
- The `Student` class inherits from the abstract `Person` class.
- Common attributes such as name are shared through inheritance.

### 4.3 Polymorphism
- The `displayDetails()` method is overridden in the `Student` class.
- This demonstrates method overriding.

### 4.4 Abstraction
- The `Person` class is declared as abstract.
- It contains an abstract method `displayDetails()` which must be implemented by subclasses.

---

## 5. Class Structure

The system consists of the following classes:

1. Person (Abstract Class)  
   - Stores common attribute: name  
   - Contains abstract method: displayDetails()  

2. Course  
   - Stores course name and course code  

3. Student  
   - Inherits from Person  
   - Stores student ID, marks, and course  
   - Contains method to calculate grade  
   - Overrides displayDetails()  

4. StudentManagementSystem  
   - Main class  
   - Creates objects and runs the program  

---

## 6. Grade Calculation Criteria

| Marks Range | Grade |
|-------------|--------|
| 70 – 100    | A      |
| 60 – 69     | B      |
| 50 – 59     | C      |
| 40 – 49     | D      |
| Below 40    | Fail   |

---

## 7. Sample Output

===== STUDENT DETAILS =====  
Student ID: 1001  
Name: John Smith  
Course: Object Oriented Programming (OOP101)  
Marks: 78  
Grade: A  

---

## 8. How to Compile and Run

Step 1: Compile the program  
javac StudentManagementSystem.java  

Step 2: Run the program  
java StudentManagementSystem  

---

## 9. Conclusion

The Student Management System successfully demonstrates the application of object-oriented programming principles in Java. The project shows proper class design, use of inheritance, abstraction, encapsulation, and polymorphism.  

This implementation can be extended further by adding multiple student support, file storage, database integration, or a graphical user interface.

 

---

