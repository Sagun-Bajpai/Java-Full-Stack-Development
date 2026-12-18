package OOPS.Abstraction;

public class Manager extends Employee implements ConductMeeting {
    public Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Manager is maintaing team");
    }

    @Override
    public void ConductMeeting() {
        System.out.println("Manager Conducting Meeting");

    }

}