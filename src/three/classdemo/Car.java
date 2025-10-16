package three.classdemo;

public class Car {
    String brand;
    String color;
    long price;
    int speed; // Initialized to 0 by default for an instance variable

    /**
     * Prints information about the car's current state (brand, speed, color, price).
     */
    public void drive() {
        // Added spaces for readable output!
        System.out.println(brand + " is driving at " + speed + " mph. It's a " + color + " car, and it cost " + price + ".");
    }
}