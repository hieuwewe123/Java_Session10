package XuatSac1;

class Elephant extends Mammal {
    public Elephant(String name, int age, boolean hasFur) {
        super(name, age, hasFur); // Voi vẫn là Mammal dù ít lông
    }

    @Override
    public void makeSound() {
        System.out.println(name + " kêu: Ối ơi ơi! (tiếng vòi rất lớn)");
    }

    public void sprayWater() {
        System.out.println(name + " đang phun nước từ vòi lên cao!");
    }
}