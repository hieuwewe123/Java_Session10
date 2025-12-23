package XuatSac2;

public class Motorcycle extends MotorVehicle {
    public Motorcycle(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started... Brmmm Brmmm!");
    }

    public void doWheelie() {
        System.out.println("Motorcycle is doing a wheelie! So cool!");
    }
}
