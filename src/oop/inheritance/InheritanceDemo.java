package oop.inheritance;

// 1. Simple Inheritance (Parent -> Child)
class Student {
    public void markAttendance() {
        System.out.println("Attendance Marked");
    }
}

class EngineeringStudent extends Student {
    public void attendLab() {
        System.out.println("Lab Attended");
    }
}

// 2. Multilevel Inheritance (Grandparent -> Parent -> Child)
class CseEngineeringStudent extends EngineeringStudent {
    public void attendCseLab() {
        System.out.println("CSE Lab Attended");
    }
}

// 3. Hierarchical Inheritance (One Parent -> Multiple Children)
class MedicalStudent extends Student {
    public void attendMedicalLab() {
        System.out.println("Medical Lab Attended");
    }
}

// 4. Multiple inheritance is not supported between Java classes because of the
/***
 * diamond problem: if two parent classes define the same method, the child
 * cannot determine which implementation to inherit.
 * Java solves this by allowing a class to implement multiple interfaces.
 * Interfaces provide a common contract, and default method conflicts must be
 * resolved explicitly in the implementing class.
 * class HybridStudent extends EngineeringStudent, MedicalStudent { }
 ****/

public class InheritanceDemo {
    public static void main(String[] args) {
        EngineeringStudent es = new EngineeringStudent();
        es.markAttendance();
        es.attendLab();

        CseEngineeringStudent cse = new CseEngineeringStudent();
        cse.markAttendance();
        cse.attendLab();
        cse.attendCseLab();

        MedicalStudent med = new MedicalStudent();
        med.markAttendance();
        med.attendMedicalLab();
    }
}
