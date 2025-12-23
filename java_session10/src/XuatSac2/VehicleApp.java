package XuatSac2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehicleApp {
    private static List<Vehicle> vehicles = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu ban đầu
        initData();

        int choice;
        do {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    displayAllVehicles();
                    break;
                case 2:
                    testOverridingStartEngine();
                    break;
                case 3:
                    testOverloadingMove();
                    break;
                case 4:
                    testRuntimePolymorphism();
                    break;
                case 5:
                    callSpecialMethods();
                    break;
                case 6:
                    addNewVehicle();
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
            System.out.println();
        } while (choice != 0);
    }

    private static void initData() {
        vehicles.add(new Car("Toyota", 2022, "Xăng"));
        vehicles.add(new Car("Tesla", 2024, "Điện"));
        vehicles.add(new Motorcycle("Honda", 2021, "Xăng"));
        vehicles.add(new Motorcycle("Yamaha", 2023, "Xăng"));
        vehicles.add(new Truck("Hino", 2020, "Dầu"));
    }

    private static void printMenu() {
        System.out.println("\n============ VEHICLE MANAGEMENT MENU ============");
        System.out.println("1. Hiển thị thông tin tất cả phương tiện");
        System.out.println("2. Kiểm tra Overriding: startEngine()");
        System.out.println("3. Kiểm tra Overloading: move()");
        System.out.println("4. Kiểm tra đa hình runtime (mảng Vehicle[])");
        System.out.println("5. Gọi các hành vi đặc trưng theo loại (Car/Motorcycle/Truck)");
        System.out.println("6. Thêm phương tiện mới");
        System.out.println("0. Thoát");
        System.out.println("==================================================");
    }

    private static void displayAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("Chưa có phương tiện nào!");
            return;
        }
        System.out.println("\n--- DANH SÁCH PHƯƠNG TIỆN ---");
        for (int i = 0; i < vehicles.size(); i++) {
            System.out.printf("\nPhương tiện #%d:\n", i + 1);
            vehicles.get(i).showInfo();
        }
    }

    private static void testOverridingStartEngine() {
        System.out.println("\n--- DEMO OVERRIDING startEngine() ---");
        for (Vehicle v : vehicles) {
            v.startEngine();
        }
    }

    private static void testOverloadingMove() {
        System.out.println("\n--- DEMO OVERLOADING move() ---");
        Vehicle sample = vehicles.get(0);
        sample.move();
        sample.move(60);
        sample.move(120);
    }

    private static void testRuntimePolymorphism() {
        System.out.println("\n--- DEMO ĐA HÌNH RUNTIME (Polymorphism) ---");
        System.out.println("Gọi startEngine() và move() trên mảng Vehicle:");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.move(80);
            System.out.println("-------------------");
        }
    }

    private static void callSpecialMethods() {
        System.out.println("\n--- CÁC HÀNH VI ĐẶC TRƯNG ---");
        for (Vehicle v : vehicles) {
            if (v instanceof Car) {
                System.out.print("Car: ");
                ((Car) v).openTrunk();
            } else if (v instanceof Motorcycle) {
                System.out.print("Motorcycle: ");
                ((Motorcycle) v).doWheelie();
            } else if (v instanceof Truck) {
                System.out.print("Truck: ");
                ((Truck) v).loadCargo();
            }
        }
    }

    private static void addNewVehicle() {
        System.out.println("\n--- THÊM PHƯƠNG TIỆN MỚI ---");
        System.out.print("Loại (1=Car, 2=Motorcycle, 3=Truck): ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Hãng (brand): ");
        String brand = sc.nextLine();

        System.out.print("Năm sản xuất: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Loại nhiên liệu (Xăng/Dầu/Điện): ");
        String fuel = sc.nextLine();

        Vehicle newVehicle = null;

        switch (type) {
            case 1:
                newVehicle = new Car(brand, year, fuel);
                break;
            case 2:
                newVehicle = new Motorcycle(brand, year, fuel);
                break;
            case 3:
                newVehicle = new Truck(brand, year, fuel);
                break;
            default:
                System.out.println("Loại không hợp lệ!");
                return;
        }

        vehicles.add(newVehicle);
        System.out.println("Đã thêm phương tiện mới!");
    }
}
