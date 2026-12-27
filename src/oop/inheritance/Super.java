package oop.inheritance;

public class Super {
    public static void main(String[] args) {
        EngineeringStudent student =
                new EngineeringStudent("Vidhi", 20, 101, "XYZ University");
        student.printDetails();
    }
}

class Student {
    String name;
    int age;
    int rollNumber;

    Student() {
    }

    Student(String name, int age, int rollNumber) {
        // "this" refers to the current object's fields.
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }

    void print() {
        System.out.println(name + " " + age + " " + rollNumber);
    }
}

class EngineeringStudent extends Student {
    String college;

    EngineeringStudent(String name, int age, int rollNumber, String college) {
        // "super" calls the Student constructor from the subclass.
        super(name, age, rollNumber);
        this.college = college;
    }

    void printDetails() {
        // "super" calls the inherited Student print method.
        super.print();
        System.out.println(college);
    }
}
