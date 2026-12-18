package OOPS.Constructor;

public class constructor1 {
    // non paramaterized contructor
    String name;
    int age;

    constructor1() {
        name = "Sagun";
        age = 24;
    }

    void output() {
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
    }

    public static void main(String[] args) {
        constructor1 person1 = new constructor1();
        person1.output();

    }

}
