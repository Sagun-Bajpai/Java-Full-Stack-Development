package OOPS.Constructor;

public class constructor {
    // default contructor
    String name;
    int age;

    void output() {
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
    }

    public static void main(String[] args) {
        constructor person1 = new constructor();
        person1.output();

    }

}
