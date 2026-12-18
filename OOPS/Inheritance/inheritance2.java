package OOPS.Inheritance;

//protected access modifier ka use hua hai for accesing inside the same package
class Car {
    protected String name;
    protected int Rs;

    protected void output() {
        System.out.println("Name = " + name);
        System.out.println("Rupees = " + Rs);
    }
}

class Thar extends Car {
};

public class inheritance2 {

    public static void main(String[] args) {
        Car obj = new Car();
        obj.name = "Thar";
        obj.Rs = 2400000;
        obj.output();

    }
}
