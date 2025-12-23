package XuatSac1;

abstract class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void showInfo() {
        System.out.println("Tên: " + name + ", Tuổi: " + age);
    }

    public abstract void makeSound();

    // Overloading phương thức eat()
    public void eat() {
        System.out.println(name + " đang ăn thức ăn thông thường.");
    }

    public void eat(String food) {
        System.out.println(name + " đang ăn " + food + ".");
    }
}
