package OOPS.Inner_Class;

class Annonymusace {
    public void display() {
        System.out.print("hello sagun");
    }
}

public class Annoymus {
    static void main() {
        // jis class ka name nhi hota use annonymus class kahete hai
        A obj = new A() {
            public void display() {
                System.out.println("Computer Science");
            }
        };
        obj.display();
    }

}
