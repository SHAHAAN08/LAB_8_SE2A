public class Bike extends Vehicle {
    int engineCC;
    String bikeType;

    void displayBike() {
        displayVehicle();

        System.out.println("Engine CC: " + engineCC);
        System.out.println("Bike Type: " + bikeType);
    }
}