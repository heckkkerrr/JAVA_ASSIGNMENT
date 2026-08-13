class Animal {
    public void sound() { System.out.println("Animal makes a sound"); }
}
class Dog extends Animal {
    @Override public void sound() { System.out.println("Dog barks"); }
}
class Cat extends Animal {
    @Override public void sound() { System.out.println("Cat meows"); }
}
public class InheritancePolymorphismDemo {
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal animal : animals) {
            animal.sound();
        }
    }
}
