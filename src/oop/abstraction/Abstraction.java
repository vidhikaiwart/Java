package oop.abstraction;

public class Abstraction {
    // Low-level abstraction: implementation details of the different car types.
    // "abstract" creates a class that cannot be instantiated directly.
    abstract static class Car {
        void start() {
            System.out.println("Car started");
        }

        // Subclasses must provide implementations for these abstract methods.
        abstract void accelerate();
        abstract void brake();
    }

    static class ElectricCar extends Car {
        // "@Override" replaces the abstract accelerate method with a concrete implementation.
        @Override
        void accelerate() {
            System.out.println("Electric car is accelerating");
        }

        // "@Override" replaces the abstract brake method with a concrete implementation.
        @Override
        void brake() {
            System.out.println("Electric car is stopping");
        }
    }

    static class FuelCar extends Car {
        // "@Override" provides the FuelCar-specific accelerate implementation.
        @Override
        void accelerate() {
            System.out.println("Fuel car is accelerating");
        }

        // "@Override" provides the FuelCar-specific brake implementation.
        @Override
        void brake() {
            System.out.println("Fuel car is stopping");
        }
    }

    // High-level abstraction: the caller uses a general Car interface.
    public static void main(String[] args) {
        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();

        car = new FuelCar();
        car.start();
        car.accelerate();
        car.brake();
    }
}
