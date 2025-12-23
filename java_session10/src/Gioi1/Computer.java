package Gioi1;

public class Computer {

    public double calculatePrice(double basePrice) {
        System.out.println("[Using basePrice only]");
        double finalPrice = basePrice;
        System.out.printf("Final Price = %.1f\n", finalPrice);
        return finalPrice;
    }

    public double calculatePrice(double basePrice, double tax) {
        System.out.println("[Using basePrice + tax]");
        // Giả sử tax là phần trăm (ví dụ: 10% -> 0.1)
        double finalPrice = basePrice + (basePrice * tax);
        System.out.printf("Final Price = %.1f\n", finalPrice);
        return finalPrice;
    }

    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("[Using basePrice + tax + discount]");
        double priceWithTax = basePrice + (basePrice * tax);
        double finalPrice = priceWithTax - (priceWithTax * discount);
        System.out.printf("Final Price = %.1f\n", finalPrice);
        return finalPrice;
    }

    public static void main(String[] args) {
        System.out.println("=== DEMO METHOD OVERLOADING - COMPUTER PRICE CALCULATION ===\n");

        Computer pc = new Computer();

        double basePrice = 1000.0;
        double tax = 0.10;      
        double discount = 0.05;  

        System.out.printf("Giá gốc: %.1f\n", basePrice);
        System.out.println("Thuế VAT: 10%");
        System.out.println("Giảm giá: 5%\n");

        System.out.println("1. Chỉ dùng giá gốc:");
        pc.calculatePrice(basePrice);

        System.out.println("\n2. Giá gốc + thuế:");
        pc.calculatePrice(basePrice, tax);

        System.out.println("\n3. Giá gốc + thuế + giảm giá:");
        pc.calculatePrice(basePrice, tax, discount);

        System.out.println("\n=== Kết thúc demo ===");
    }
}