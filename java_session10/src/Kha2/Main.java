package Kha2;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMO OVERRIDING - TÍNH DIỆN TÍCH HÌNH HỌC ===\n");

        Shape s1 = new Rectangle(2, 3);
        Shape s2 = new Circle(1);

        System.out.printf("Diện tích hình chữ nhật (2 x 3) = %.2f\n", s1.area());
        System.out.printf("Diện tích hình tròn (bán kính 1) = %.2f\n", s2.area());

        System.out.println("\n=== Kết thúc chương trình ===");
    }
}