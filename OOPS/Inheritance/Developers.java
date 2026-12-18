package OOPS.Inheritance;
//child class
public class Developers extends Employee {

    // default constructor
    public Developers() {

    }

    // parametarized constructor
    public Developers(String name, int age, double salary) {
        super(name, age, salary);
    }

    public void child() {
        System.out.println("Sagun");
    }

}
