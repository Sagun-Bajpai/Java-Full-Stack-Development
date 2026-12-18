package MultiThreadingChap12.priority;

class MyThreadP extends Thread{
    public MyThreadP(String name) {
        super(name);
    }
    public void run() {
        int i = 34;
        System.out.println("Thank you");
        while(true){
            System.out.println("Thank You :" + this.getName());
        }

    }

}
public class threading_Priority {
    public static void main(String[]args){
        MyThreadP t1=new MyThreadP("sagun");
        MyThreadP t2=new MyThreadP("sagun");
        MyThreadP t3=new MyThreadP("Krishna(most priority)");
        t3.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        t3.start();



    }
}
