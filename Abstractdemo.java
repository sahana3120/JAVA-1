abstract class Vehicle {
    abstract void calculateSpeed(double distance, double time);
    abstract void calculateVelocity(double displacement, double time);
}

class Car extends Vehicle {
    void calculateSpeed(double distance, double time) {
        System.out.println("Car Speed: " + (distance / time));
    }

    void calculateVelocity(double displacement, double time) {
        System.out.println("Car Velocity: " + (displacement / time));
    }
}

class Bike extends Vehicle {
    void calculateSpeed(double distance, double time) {
        System.out.println("Bike Speed: " + (distance / time));
    }

    void calculateVelocity(double displacement, double time) {
        System.out.println("Bike Velocity: " + (displacement / time));
    }
}

public class Abstractdemo {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        v1.calculateSpeed(60, 2);
        v1.calculateVelocity(100, 2);

        Vehicle v2 = new Bike();
        v2.calculateSpeed(90, 1.5);
        v2.calculateVelocity(50, 1.5);
    }
}