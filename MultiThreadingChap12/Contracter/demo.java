package MultiThreadingChap12.Contracter;

class MyThread extends Thread{
    public MyThread(String name){
        super(name);
    }
    public void run(){
        int i=34;
        System.out.println("Thank you");
//        while(true){
//            System.out.println("I am thread for running");
//        }
    }
}

public class demo {
    public static void main(String[]args){
        MyThread t=new MyThread("Sagun");
        t.start();
        System.out.println("this is my id =: "+ t.getId());
        System.out.println("this is my id =: "+ t.getName());

    }
}
