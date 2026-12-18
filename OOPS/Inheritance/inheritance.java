package OOPS.Inheritance;

//inheritance parent chalid relationship using extends keyword
class Student {
    String name;
    int age;

    void output() {
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
    }

    class teacher extends Student {

    }
}

public class inheritance {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.name = "Sagun";
        obj.age = 24;
        obj.output();

    }

}
