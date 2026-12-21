package Collection_FrameWork_Java;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Arrays;

public class Hah_Set {
    public static void main(String[]args){
        //it does not allow duplicate value only contains unique value
        HashSet<Integer> set1=new HashSet<>();
        set1.add(12);
        set1.add(13);
        set1.add(12);
        set1.add(14);
        set1.add(13);
        System.out.println(set1);
        Iterator<Integer> ite=set1.iterator();
        while(ite.hasNext()){
            System.out.println(ite.next());
        }
        set1.remove(12);//value ke according delete krta hai
        System.out.println(set1);
        System.out.println(set1.size());

        Object[]arr=set1.toArray();//hashset convert the array
        System.out.println(arr[0]);

        System.out.println(set1.contains(14));

    }
}
