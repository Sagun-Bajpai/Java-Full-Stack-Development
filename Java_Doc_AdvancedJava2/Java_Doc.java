package Java_Doc_AdvancedJava2;
/**
 * This clas is Demonstrate what is Java Docs and how is it Use in industry.
* @author Harry (CodeWithHarry)
* @version 0.1
* @since 2002
* @see <a href="https://docs.oracle.com/en/java/javase/21/docs/api/index.html" target="_blank">Java Docs</a>
* */
public class Java_Doc {
    public static int add(int a,int b){
        return a+b;
    }
    public static void main(String[]args){
        int sum=add(4,6);
        System.out.println(sum);

    }
}
