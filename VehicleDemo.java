public class VehicleDemo {
    public static void main(String[] args) {

        Car car = new Car();

        car.brand = "Toyota";
        car.model = "Corolla";
        car.year = 2024;
        car.doors = 4;
        car.fuelType = "Petrol";

        System.out.println("----- CAR INFORMATION -----");
        car.displayCar();

        Bike bike = new Bike();

        bike.brand = "Honda";
        bike.model = "CD 70";
        bike.year = 2023;
        bike.engineCC = 70;
        bike.bikeType = "Standard";

        System.out.println("\n----- BIKE INFORMATION -----");
        bike.displayBike();
    }
}