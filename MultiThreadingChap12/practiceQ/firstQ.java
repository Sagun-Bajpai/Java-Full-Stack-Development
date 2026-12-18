//write a program to print good morning and wellcome continuously on the screen in java using thread.
//add sleep method in welcome thred of que1 to dwlay its execution for 200ms.
//Demonstrate getPriority() and setPriority() methods in java Threads.
// How do you get state of a given thread in java.
// How do you get reference to the current thread in java?
package MultiThreadingChap12.practiceQ;


class MyThread1 extends Thread{
    public void run(){
//        while(true){
//            System.out.println("ThankYou");
//        }
    }
}

class MyThread2 extends Thread{
    public void run(){
        while(true){
            try{
                Thread.sleep(200);
            }catch (Exception e){
                System.out.println(e);
            }

            System.out.println("Wellcome");
        }
    }
}
public class firstQ {
    public static void main(String[]args){
        MyThread1 t1=new MyThread1();
        MyThread2 t2=new MyThread2();
        t1.setPriority(6);
        t2.setPriority(9);
        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(t2.getState());

        t1.start();
        t2.start();
        //state convert new to runnable
        System.out.println(t2.getState());
        System.out.println(Thread.currentThread().getState());




    }
}
