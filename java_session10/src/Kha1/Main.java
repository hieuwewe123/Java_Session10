package Kha1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMO KẾ THỪA - Animal và Dog ===\n");

        Dog d = new Dog("Buddy");

        System.out.print("Dog " + d.name + " says: ");
        d.makeSound();

        System.out.println("\n=== Kết thúc chương trình ===");
    }
}
