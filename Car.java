public class Car extends Vehicle {
    int doors;
    String fuelType;

    void displayCar() {
        displayVehicle();

        System.out.println("Doors: " + doors);
        System.out.println("Fuel Type: " + fuelType);
    }
}