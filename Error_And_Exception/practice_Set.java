package Error_And_Exception;

import java.util.Scanner;

/*q1. write a Java program to demonstrate syntax, logical & runtime errors.
* q2. write a Java program that prints "HaHa" during Arithmetic exception and "HEHE" during an Illegal argument exception.
* q3. write a program that allows you to keep accessing an array until a valid index is given . if max retries exceed 5 print "Error".
* q4, Modify program in Q3 to throw a custom Exception if max retries are reached.
* q5. Wrap the program in q3 inside a method which throws your custom Exception.
*/
public class practice_Set {
    public static void main(String[]args){
        int a=7888-25;
        System.out.println(a);//syntax error

        try{
            int b=666/0;
        }catch(ArithmeticException e){
            System.out.println("HaHa");
        }catch(IllegalArgumentException e){
            System.out.println("HeHe");
        }

        //q3
        boolean flag=true;
        int []arr=new int[3];
        arr[0]=15;
        arr[1]=16;
        arr[2]=17;


        Scanner sc=new Scanner(System.in);
        int index;
        int i=0;
        while(flag && i<5){

            try{
                System.out.println("Enter the value of index ");
                index=sc.nextInt();
                System.out.println("The value of arr[index] is "+ arr[index]);
                break;
            }catch(Exception e){
                System.out.println("Invalid Index");
                i++;
            }
            if(i>=5){
                System.out.println("Error");
            }

        }


    }
}
