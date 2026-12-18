package OOPS.Inner_Class;

interface L {
    void display();
}

public class lamda {
    static void main() {
        // that is lamda expression
        L obj = () -> {
            System.out.println("Hello World");

        };
        obj.display();
    }
}
