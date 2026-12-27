package oop.encapsulation;

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(0);
        account.deposit(500);
        account.withdraw(300);
        System.out.println("Balance: " + account.getBalance()); // 200.0

        Student student = new Student("Vidhi", 101, 20, "XYZ University");
        student.setName("Vidhi");
        System.out.println("Student: " + student.getName());
    }
}

// Encapsulation keeps data and the methods that use it together in one class.
class BankAccount {
    // Access modifier "private" prevents direct access from outside this class.
    private double balance;

    // "public" allows other classes to create and use a BankAccount.
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        }
    }

    // Public methods provide controlled ways to change the private balance.
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    // Getter: returns the private balance without allowing direct modification.
    public double getBalance() {
        return balance;
    }
}

class Student {
    // Private fields hide the student's data from direct outside access.
    private String name;
    private int rollNumber;
    private int age;
    private String college;

    public Student(String name, int rollNumber, int age, String college) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.age = age;
        this.college = college;
    }

    // Getter: lets other classes read the private name.
    public String getName() {
        return name;
    }

    // Setter: changes the private name after checking the value.
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public int getAge() {
        return age;
    }

    public String getCollege() {
        return college;
    }

    // Setter: provides controlled access for changing the private college.
    public void setCollege(String college) {
        this.college = college;
    }
}