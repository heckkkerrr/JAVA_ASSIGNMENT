class RuntimeAnimal { void sound() { System.out.println("Animal sound"); } }
class RuntimeDog extends RuntimeAnimal { @Override void sound() { System.out.println("Dog barks"); } }
public class RuntimePolymorphismDemo {
    public static void main(String[] args) {
        RuntimeAnimal animal = new RuntimeDog();
        animal.sound();
    }
}
