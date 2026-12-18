package Collection_FrameWork_Java;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class ArrayList_Java {
    public static void main(String[]args) throws NoSuchElementException {
        ArrayList<Integer> l1=new ArrayList<>(100);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.add(5);
        for(int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
        l1.trimToSize();
        l1.add(6);
        System.out.println(l1);
        l1.addLast(90);
        l1.addFirst(00);
        System.out.println(l1.getFirst());
        System.out.println(l1.getLast());
        System.out.println(l1.contains(90));
        l1.clear();
        System.out.println(l1);
        try{
            System.out.println(l1.getLast());
        }catch(Exception e){
            System.out.println(e);

        }




    }
}
