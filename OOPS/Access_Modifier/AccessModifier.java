package OOPS.Access_Modifier;

//public access modifier
class Person {
    public int age;

    void output() {
        System.out.println("age = " + age);
    }
}

public class AccessModifier {
    public static void main(String[] args) {
        Person obj = new Person();
        obj.age = 25;
        obj.output();

    }

}
