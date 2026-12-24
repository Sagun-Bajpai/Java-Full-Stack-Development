package Annotation_Java;


class SamsungPhone extends Laptop{
    String name;
    int price;
    @Override
    public void print(){
        System.out.println("The Phone is 20Max pro ");
        System.out.println("The price is 1000001 ");
    }
    @Deprecated
    public int sum(int a,int b){
        return a+b;
    }

}
public class Phone {
    //@SuppressWarnings("deprecation")
    public static void main(String[]args){
        SamsungPhone p1=new SamsungPhone();
        p1.print();
        System.out.println(p1.sum(2,4));


    }
}
