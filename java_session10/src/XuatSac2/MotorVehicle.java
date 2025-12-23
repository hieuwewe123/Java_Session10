package XuatSac2;

abstract class MotorVehicle extends Vehicle {
    protected String fuelType;

    public MotorVehicle(String brand, int year, String fuelType) {
        super(brand, year);           // Gọi constructor lớp cha
        this.fuelType = fuelType;
    }

    @Override
    public void showInfo() {
        super.showInfo();             // Gọi showInfo() của lớp cha
        System.out.println("Fuel type: " + fuelType);
    }
}