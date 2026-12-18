package OOPS.Constructor;

public class constructor2 {
    String name;
    int age;

    constructor2(String name, int age) {
        this.name = name;
        this.age = age;

    }

    void output() {
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
    }

    public static void main(String[] args) {
        constructor2 person = new constructor2("Sagun", 24);
        person.output();

    }

}
