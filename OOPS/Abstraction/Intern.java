package OOPS.Abstraction;

public class Intern extends Employee {
    public Intern(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Intern is doing work learning and implementation.");
    }

}
