package oop.polymorphism;

class Parent {
    static void fun() {
        System.out.println("Parent static fun()");
    }

    final void rule() {
        System.out.println("Parent final rule() - cannot be overridden");
    }

    void action() {
        System.out.println("Parent action()");
    }
}

class Child extends Parent {
    // Hides Parent.fun() rather than dynamically overriding it.
    static void fun() {
        System.out.println("Child static fun()");
    }

    // Cannot override final method rule() from Parent.
    @Override
    void action() {
        System.out.println("Child action()");
    }
}

public class StaticFinalPolymorphismDemo {
    public static void main(String[] args) {
        Parent ref = new Child();

        // Static binding: calls Parent.fun() based on reference type Parent.
        Parent.fun();
    

        // Dynamic binding: calls Child.action() based on runtime object Child.
        ref.action();

        // Final method is inherited as-is.
        ref.rule();
    }
}
