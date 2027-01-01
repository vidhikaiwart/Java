package oop.polymorphism;

// Static Polymorphism (Method Overloading)
class Runner {
    void run() {
        System.out.println("Running at normal pace");
    }

    void run(boolean chasedByDog) {
        if (chasedByDog) {
            System.out.println("Running fast because a dog is chasing");
        } else {
            run();
        }
    }
}

// Dynamic Polymorphism (Method Overriding)
abstract class Animal {
    abstract void run();
}

class Dog extends Animal {
    @Override
    void run() {
        System.out.println("Dog is running");
    }
}

class Duck extends Animal {
    @Override
    void run() {
        System.out.println("Duck is waddling/running");
    }
}

class Human extends Animal {
    @Override
    void run() {
        System.out.println("Human is running");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        // Static calling / compile-time polymorphism:
        // The compiler selects run() or run(boolean) using the method name
        // and argument types. This happens before the program runs.
        Runner runner = new Runner();
        runner.run();
        runner.run(true);

        // Dynamic calling / runtime polymorphism:
        // animal has the compile-time type Animal, but its method call is sent
        // to the run() implementation of the actual object created at runtime.
        String type = "human";
        Animal animal;
        if (type.equals("duck")) {
            animal = new Duck();
        } else if (type.equals("human")) {
            animal = new Human();
        } else {
            animal = new Dog();
        }
        animal.run();
    }
}
