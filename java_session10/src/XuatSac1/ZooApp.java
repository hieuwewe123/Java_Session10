package XuatSac1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooApp {
    private static List<Animal> animals = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Thêm dữ liệu mẫu
        initData();

        int choice;
        do {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.println();
            switch (choice) {
                case 1:
                    displayAllAnimals();
                    break;
                case 2:
                    testOverridingMakeSound();
                    break;
                case 3:
                    testOverloadingEat();
                    break;
                case 4:
                    testRuntimePolymorphism();
                    break;
                case 5:
                    callSpecialBehaviors();
                    break;
                case 6:
                    addNewAnimal();
                    break;
                case 0:
                    System.out.println("Tạm biệt! Hẹn gặp lại ở sở thú!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
            System.out.println();
        } while (choice != 0);
    }

    private static void initData() {
        animals.add(new Dog("Buddy", 3, true));
        animals.add(new Dog("Max", 5, true));
        animals.add(new Cat("Miu", 2, true));
        animals.add(new Cat("Luna", 4, true));
        animals.add(new Elephant("Dumbo", 12, false));
    }

    private static void printMenu() {
        System.out.println("================ ZOO MANAGEMENT MENU ================");
        System.out.println("1. Hiển thị thông tin tất cả động vật");
        System.out.println("2. Kiểm tra Overriding: makeSound()");
        System.out.println("3. Kiểm tra Overloading: eat()");
        System.out.println("4. Kiểm tra đa hình runtime (Polymorphism)");
        System.out.println("5. Gọi các hành vi đặc trưng (Dog/Cat/Elephant)");
        System.out.println("6. Thêm động vật mới");
        System.out.println("0. Thoát");
        System.out.println("=====================================================");
    }

    private static void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("Hiện tại sở thú chưa có con nào!");
            return;
        }
        System.out.println("--- DANH SÁCH ĐỘNG VẬT TRONG SỞ THÚ ---");
        for (int i = 0; i < animals.size(); i++) {
            System.out.printf("\nĐộng vật #%d:\n", i + 1);
            animals.get(i).showInfo();
        }
    }

    private static void testOverridingMakeSound() {
        System.out.println("--- DEMO OVERRIDING makeSound() ---");
        for (Animal a : animals) {
            a.makeSound();
        }
    }

    private static void testOverloadingEat() {
        System.out.println("--- DEMO OVERLOADING eat() ---");
        Animal sample = animals.get(0);
        sample.eat();
        sample.eat("xương");
        sample.eat("cá");
    }

    private static void testRuntimePolymorphism() {
        System.out.println("--- DEMO ĐA HÌNH RUNTIME ---");
        System.out.println("Gọi makeSound() và eat() trên danh sách Animal:");
        for (Animal a : animals) {
            System.out.print("→ ");
            a.makeSound();
            a.eat("thức ăn ngon");
            System.out.println("-------------------");
        }
    }

    private static void callSpecialBehaviors() {
        System.out.println("--- CÁC HÀNH VI ĐẶC TRƯNG ---");
        for (Animal a : animals) {
            if (a instanceof Dog) {
                System.out.print("Chó: ");
                ((Dog) a).fetchBall();
            } else if (a instanceof Cat) {
                System.out.print("Mèo: ");
                ((Cat) a).climbTree();
            } else if (a instanceof Elephant) {
                System.out.print("Voi: ");
                ((Elephant) a).sprayWater();
            }
        }
    }

    private static void addNewAnimal() {
        System.out.println("--- THÊM ĐỘNG VẬT MỚI ---");
        System.out.print("Loại (1=Chó, 2=Mèo, 3=Voi): ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Tuổi: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Có lông không? (true/false): ");
        boolean hasFur = sc.nextBoolean();
        sc.nextLine();

        Animal newAnimal = null;

        switch (type) {
            case 1:
                newAnimal = new Dog(name, age, hasFur);
                break;
            case 2:
                newAnimal = new Cat(name, age, hasFur);
                break;
            case 3:
                newAnimal = new Elephant(name, age, hasFur);
                break;
            default:
                System.out.println("Loại không hợp lệ!");
                return;
        }

        animals.add(newAnimal);
        System.out.println("Đã thêm " + name + " vào sở thú!");
    }
}
