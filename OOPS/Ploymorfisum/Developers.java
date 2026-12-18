package OOPS.Ploymorfisum;

//child class
public class Developers extends Employee {

    public Developers() {

    }

    public Developers(String name, int age, double salary) {
        super(name, age, salary);
    }

    @Override // means two method name same but one is parent method second is child method
    public void show() {
        System.out.println("this is child message ");
    }
}