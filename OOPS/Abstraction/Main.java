package OOPS.Abstraction;

//ek It company ke liye application develop krr rhe hai
public class Main {

    public static void main(String[] args) {
        Developer d = new Developer(1234, "sagun", 100000);
        d.login();

        Manager m = new Manager(2020, "mohan", 50000);
        m.work();
        d.ConductMeeting();
        m.ConductMeeting();

    }

}
