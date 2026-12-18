package OOPS.Access_Modifier;

//private access modifier it means encapsulation
class Person1 {
    private int age;

    void setAge(int age) {
        this.age = age;
    }

    int getAge() {
        return age;
    }
}

public class AccessModifier1 {

    public static void main(String[] args) {
        Person1 obj = new Person1();
        obj.setAge(24);
        System.out.println(obj.getAge());
    }

}
