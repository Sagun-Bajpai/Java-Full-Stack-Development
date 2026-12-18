package OOPS.Ploymorfisum;

//parent class
public class Employee {
    String name;
    int age;
    double salary;

    // Default Contructor
    public Employee() {

    }

    // parameterized contructor
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public void show() {
        System.out.println("Name : " + name);
        System.out.println("agr : " + age);
        System.out.println("Salary :" + salary);
    }

    public void show(String name, int age) {
        System.out.println("My Name is Sagun:");

    }

}
