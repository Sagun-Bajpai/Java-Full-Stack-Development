import java.util.Scanner;

class Occurancesarray {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int []arr={1,2,3,4,5,2,2,2,2};
        int result = occurance(arr);
        System.out.println("total number of 2 is:"+result);

    }
    public static int occurance(int[]arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==2){
                count++;
            }

        }
        return count;
    }

}
