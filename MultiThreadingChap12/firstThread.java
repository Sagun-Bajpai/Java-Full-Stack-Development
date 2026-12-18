package MultiThreadingChap12;


class myThread2 extends Thread{
    @Override
    public void run(){
        int i=0;
        while(i<1000){
            System.out.println("Thread2 is cokking");
            System.out.println("I am happy");
            i++;
        }

    }

}

class myThread3 extends Thread{
    @Override
    public void run(){
        while(true){
            System.out.println("Thread3 is chatting");
            System.out.println("I am sad");
        }

    }

}
public class firstThread {
    public static void main(String[]args){
        myThread2 t2=new myThread2();
        myThread3 t3= new myThread3();
        t2.start();
        t3.start();

    }
}
