import java.util.*;
public class Sumandavg {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int []arr={1,2,3,4,5};
        System.out.println("sum of arr:"+sum(arr));
        System.out.println("average of arr:"+avg(arr));

    }
    public static int sum(int[]arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+= arr[i];
        }
        return sum;
    }
    public static int avg(int[]arr){
        int avg=sum(arr)/arr.length;
        return avg;
    }
}
