package oop.superkeyword;

class Person {
    protected String name;

    Person(String name) {
        this.name = name;
    }

    void printDetails() {
        System.out.println("Person name: " + name);
    }
}

class Student extends Person {
    private final String name;

    Student(String personName, String studentName) {
        super(personName);
        this.name = studentName;
    }

    @Override
    void printDetails() {
        System.out.println("Parent name: " + super.name);
        System.out.println("Student name: " + this.name);
        super.printDetails();
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Student student = new Student("Alex Parent", "Alex Student");
        student.printDetails();
    }
}
