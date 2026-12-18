package OOPS.Inheritance;
//parent class
public class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee() {

    }

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;

    }

    public void show() {
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Salary:" + salary);

    }

}
