package Gioi2;

public class Car {
    private int currentSpeed = 0;

    public void accelerate() {
        currentSpeed += 10;
        System.out.println("Car accelerates by default: +10 km/h");
        printStatus();
    }

    public void accelerate(int speed) {
        if (speed < 0) {
            System.out.println("Không thể tăng tốc với giá trị âm!");
            return;
        }
        currentSpeed += speed;
        System.out.println("Car accelerates by " + speed + " km/h");
        printStatus();
    }

    public void accelerate(int speed, int seconds) {
        if (speed < 0 || seconds < 0) {
            System.out.println("Tốc độ hoặc thời gian không được âm!");
            return;
        }
        int increase = speed * seconds;
        currentSpeed += increase;
        System.out.println("Car accelerates " + increase + " km/h (speed x time)");
        printStatus();
    }

    public void printStatus() {
        System.out.println("Current speed: " + currentSpeed + " km/h");
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== DEMO METHOD OVERLOADING - CAR ACCELERATE ===\n");

        Car myCar = new Car();

        System.out.println("Gọi accelerate() mặc định:");
        myCar.accelerate();

        System.out.println("Gọi accelerate(20):");
        myCar.accelerate(20);

        System.out.println("Gọi accelerate(20, 1)  → tăng 20 km/h:");
        myCar.accelerate(20, 1);

        System.out.println("Gọi accelerate(10, 3) → tăng 30 km/h:");
        myCar.accelerate(10, 3);

        System.out.println("Thử tăng tốc âm (demo kiểm tra):");
        myCar.accelerate(-15);
    }
}
