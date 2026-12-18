package MultiThreadingChap12;


class myThread1 extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }
}
public class ThreadLearn {
    public static void main(String[]args){
        myThread1 t=new myThread1();
        t.start();

    }
}
