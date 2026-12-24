package Annotation_Java;

class Laptop{
    String name;
    int price;

    public void print(){
        System.out.println("Laptop name is: "+name);
        System.out.println("Laptop price is: "+price);
    }

}

class Laptop1 extends Laptop{
    public void show(){
        System.out.println("My new Laptop by in 2026.");

    }

}
public class LaptopBrand {
    public static void main(String[]args){
        Laptop obj=new Laptop();
        obj.name="Lenevo";
        obj.price=120000;
        obj.print();

        Laptop1 obj1=new Laptop1();
        obj1.name="Acer";
        obj1.price=50000;
        obj1.print();
        obj1.show();





    }
}
