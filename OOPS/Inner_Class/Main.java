package OOPS.Inner_Class;

//A is the outer class and B is the inner class ,B acces using A
class A {
    String name;

    public void display() {
        System.out.println("Hum aur Code");
    }

    // inner class me static keyword use krr skte hai
    static class B {
        public void show() {
            System.out.println("Sagun");
        }
    }
}

public class Main {
    static void main() {
        A obj = new A();
        obj.name = "Sagun";
        obj.display();
        // A.B obj2=obj.new B();
        // obj2.show();
        A.B obj3 = new A.B();
    }

}
