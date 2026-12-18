package Error_And_Exception;

import java.util.Scanner;

public class first {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        //syntax erroe occure when we does not use semicolon are data type
        int n=5;
        int a=2;
        System.out.println(n*a);

        //logical error
        System.out.println("print all prime number between 1 to 10");
        System.out.println(2);
        for(int i=1;i<5;i++){
            System.out.println(2*i+1);
        }

        //runtime error
        int k=sc.nextInt();
        System.out.println("the division of the digit is 1000 :" + 1000/k);


    }
}
