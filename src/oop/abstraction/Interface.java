package oop.abstraction;

// An interface defines the methods a class must implement.
interface Car {
    void start();
    void accelerate();
    void brake();
}

// Implements the Car interface using fuel-car behavior.
class FuelCar implements Car {
    @Override
    public void start() {
        System.out.println("Fuel car has started");
    }

    @Override
    public void accelerate() {
        System.out.println("Fuel car is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Fuel car is stopping");
    }
}

// Implements the Car interface using electric-car behavior.
class ElectricCar implements Car {
    @Override
    public void start() {
        System.out.println("Electric car has started");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric car is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Electric car is stopping");
    }
}

public class Interface {
    public static void main(String[] args) {
        // The variable is of type Car, but the implementation is ElectricCar.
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
