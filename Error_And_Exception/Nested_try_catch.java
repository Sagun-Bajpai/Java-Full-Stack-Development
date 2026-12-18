package Error_And_Exception;

import java.util.Scanner;

public class Nested_try_catch {
    public static void main(String[]args){
        int[]arr= new int[3];
        arr[0]=12;
        arr[1]=14;
        arr[2]=16;

        Scanner sc=new Scanner(System.in);
        boolean flag=true;
        while(flag){
            System.out.println("Enter the value of index");
            int idx=sc.nextInt();

            try{
                System.out.println("Welcome to the video 82");
                try{
                    System.out.println(arr[idx]);
                }catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Sorry this index does not exist");
                    System.out.println("Exception in level 2");
                }
            }catch(Exception e){
                System.out.println("Exception in level 1");
            }

        }
        System.out.println("Thank you for using this program");

    }
}
