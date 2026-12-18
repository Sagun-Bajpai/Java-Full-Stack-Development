package OOPS.Exception;

public class Genericks {

    public static <T extends Number> void show(T n) {
        System.out.println(n.hashCode());
        System.out.println(n);
    }

    public static <T> void display(T n[]) {
        for (T t : n) {
            System.out.print(" " + t);
        }
    }

    static void main() {
        // show("Hello");
        // int a = 20;
        // show(a);

        // Integer[] age = { 22, 25, 30, 35 };
        // display(age);

        MyClass obj = new MyClass();
        obj.hashCode();
    }

}
