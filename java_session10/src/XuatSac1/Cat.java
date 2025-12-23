package XuatSac1;

class Cat extends Mammal {
    public Cat(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " kêu: Meo meo meooo!");
    }

    public void climbTree() {
        System.out.println(name + " đang trèo lên cây thật nhanh!");
    }
}
