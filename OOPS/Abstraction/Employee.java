package OOPS.Abstraction;

//jo bhi commen chize hoti hai unko hum parent class me rkh dete hai
public abstract class Employee {

    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void login() {
        System.out.println(name + " is Login");

    }

    public void logout() {
        System.out.println(name + " is Logout");

    }

    public abstract void work();

}
