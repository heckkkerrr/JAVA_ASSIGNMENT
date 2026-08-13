class SuperClass { void show() { System.out.println("SuperClass show method"); } }
class SubClass extends SuperClass {
    @Override void show() { super.show(); System.out.println("SubClass show method"); }
}
public class MethodOverridingSuperDemo {
    public static void main(String[] args) {
        SubClass obj = new SubClass();
        obj.show();
    }
}
