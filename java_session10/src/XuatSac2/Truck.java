package XuatSac2;

public class Truck extends MotorVehicle {
    public Truck(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine started... powerful rumble!");
    }

    public void loadCargo() {
        System.out.println("Truck is loading heavy cargo...");
    }
}
