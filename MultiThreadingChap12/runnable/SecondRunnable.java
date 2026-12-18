package MultiThreadingChap12.runnable;

class MyThreading1 implements Runnable{
   public void run(){
        System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");
       System.out.println("I am a thread 1 not a threat 1");


    }
}

class MyThreading2 implements Runnable{
    public void run(){
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        System.out.println("I am a thread 2 not a threat 2");
        
    }
}
public class SecondRunnable {
    public static void main(String[]args){
        MyThreading1 bullet1=new MyThreading1();
        MyThreading2 bullet2=new MyThreading2();

        Thread gun1=new Thread(bullet1);
        Thread gun2=new Thread(bullet2);
        gun1.start();
        gun2.start();

    }
}
