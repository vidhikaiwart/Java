package oop.constructors;

// A constructor initializes an object when it is created using new.
// It has the same name as the class and no return type.
// Constructors are needed to assign initial values and prepare an object for use.
class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    // Non-parameterized constructor: creates a Student with default values.
    // It calls the parameterized constructor using this(...).
    Student() {
        this("Unknown", 0, 0, "Unknown");
    }

    // Parameterized constructor overload: receives a name and uses defaults for other fields.
    Student(String name) {
        this(name, 0, 0, "Unknown");
    }

    // Parameterized constructor overload: receives a name and age.
    Student(String name, int age) {
        this(name, age, 0, "Unknown");
    }

    // Parameterized constructor: receives values for every field and initializes the object.
    Student(String name, int age, int rollNumber, String college) {
        // this refers to the current object; it distinguishes fields from parameters.
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
    }

    void printDetails() {
        System.out.println(name + " " + age + " " + rollNumber + " " + college);
    }
}

public class Constructors {
    public static void main(String[] args) {
        // new calls the constructor, and the argument list selects which overload to execute.
        Student s1 = new Student();
        Student s2 = new Student("Alice", 20);
        Student s3 = new Student("Vidhi", 20, 101, "IIT Guwahati");
        s1.printDetails();
        s2.printDetails();
        s3.printDetails();
    }
}