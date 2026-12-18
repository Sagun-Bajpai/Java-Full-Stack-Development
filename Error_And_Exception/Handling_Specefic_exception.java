package Error_And_Exception;

import java.util.Scanner;

public class Handling_Specefic_exception {
    public static void main(String[]args){
        int[]arr=new int[3];
        arr[0]=23;
        arr[1]=25;
        arr[2]=27;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the index of array ");
        int idx=sc.nextInt();

        System.out.println("Enter the number you want to devide the value  ");
        int number=sc.nextInt();

        try {
            System.out.println("The value at array index entered is : " + arr[idx]);
            System.out.println("The value of array-value/number is : "+ arr[idx]/number);
        } catch (ArithmeticException e) {
             System.out.println("ArithmeticException occured");
             System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException occured");
            System.out.println(e);
        }
        catch (Exception e) {
            System.out.println("Some other exception occured");
            System.out.println(e);
        }
    }
}
