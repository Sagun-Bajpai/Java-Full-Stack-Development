package Error_And_Exception;

public class Exception_try {
    public static void main(String[]args){
        int a=6000;
        int b=0;

        try{
            int c=a/b;
            System.out.println("The result is : "+ c);

        }catch(Exception e){
            System.out.println("The failed result.");
            System.out.println(e);

        }
        System.out.println("End the program");

    }
}
