package oop.classes;

/*
 * Class: A blueprint that defines an object's fields and methods.
 * Object: An instance of a class, with its own field values.
 * new: A keyword that creates an object and returns its reference.
 */
// Student is the class (blueprint) defining the fields and behaviors below.
class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendance() {
        System.out.println("Attendance marked by " + name);
    }

    void print() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("College: " + college);
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {
        // Each new Student() creates a separate object; s1 and s2 hold their references.
        Student s1 = new Student();
        Student s2 = new Student();

        // The two objects can store different values in the same fields.
        s1.name = "Vidhi";
        s1.age = 20;
        s1.rollNumber = 1001;
        s1.college = "IIT Guwahati";

        s2.name = "Chhaya";
        s2.age = 21;
        s2.rollNumber = 102;
        s2.college = "IIT Guwahati";

        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();
    }
}