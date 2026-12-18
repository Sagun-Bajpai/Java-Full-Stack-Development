package OOPS.Abstraction;

public class Developer extends Employee implements ConductMeeting {
    public Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Developer is doing coding");
    }

    @Override
    public void ConductMeeting() {
        System.out.println("Developer");

    }

}