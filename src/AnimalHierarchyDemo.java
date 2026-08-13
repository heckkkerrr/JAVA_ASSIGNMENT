abstract class AnimalBase { abstract void sound(); }
class DogAnimal extends AnimalBase { @Override void sound() { System.out.println("Dog says: Woof"); } }
class CatAnimal extends AnimalBase { @Override void sound() { System.out.println("Cat says: Meow"); } }
public class AnimalHierarchyDemo {
    public static void main(String[] args) {
        AnimalBase[] animals = {new DogAnimal(), new CatAnimal()};
        for (AnimalBase animal : animals) {
            animal.sound();
        }
    }
}
