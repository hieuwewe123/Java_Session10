package XuatSac2;

public class Car extends MotorVehicle {
    public Car(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started smoothly... Vroom Vroom!");
    }

    public void openTrunk() {
        System.out.println("Car trunk opened. Ready to load shopping bags!");
    }
}
