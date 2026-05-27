interface Animal {
    void animalSound();
    void run();
}
class Dog implements Animal {

    public void animalSound() {
        System.out.println("Dog barks");
    }

    public void run() {
        System.out.println("Dog runs fast");
    }
}
public class Mainfunction {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.animalSound();
        d.run();
    }
}

