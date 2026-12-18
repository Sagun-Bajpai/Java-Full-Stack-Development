package Error_And_Exception;


public class finally_Exception {
    public static int greet(){
        try{
            int a=50;
            int b=0;
            int c=a/b;
            System.out.println(c);
            return c;

        }catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("cleaning up resources ... this is end of this program.");
        }
        return 0;

    }
    public static void main(String[]args){
        greet();
//        int k=greet();
//        System.out.println(k);



    }
}
