package MultiThreadingChap12.Contracter;

class MyThr implements Runnable{
//    public MyThr(Runnable r,String name){
//        super(r,name);
//    }
    public void run(){
        System.out.println("hello modak i am thread");
        System.out.println("Thread is "+ Thread.currentThread().getName());
    }
}
public class Runable_and_String {
    public static void main(String[]args){
        MyThr t=new MyThr();
        Thread r=new Thread(t,"sagun");
        r.start();
        System.out.println(34 + " "+ r.getName() +" this is id : "+ r.getId());

    }
}
