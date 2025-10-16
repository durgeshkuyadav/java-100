package three.classdemo;

public class mainClassDemo {
    public static void main(String[] args) {
        // --- Car 1 ---
        Car car1 = new Car();
        car1.color = "red";
        car1.price = 100000;
        car1.brand = "tata";
        car1.speed = 60;

        System.out.println("--- Car 1 Details ---");
        car1.drive();

        // --- Car 2: Added a new Car object ---
        Car car2 = new Car();

        // Set the properties for car2
        car2.color = "blue";
        car2.price = 250000;
        car2.brand = "ford";
        car2.speed = 95;

        System.out.println("\n--- Car 2 Details ---");
        // Call the drive method for car2
        car2.drive();
    }
}