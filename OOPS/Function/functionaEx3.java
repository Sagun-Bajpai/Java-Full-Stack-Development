package OOPS.Function;

public class functionaEx3 {
    // write a function to check even number or not
    static boolean even(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(even(8));

    }

}
