package Collection_FrameWork_Java;

import java.util.LinkedList;

public class Linked_List {
    public static void main(String[]args){
        LinkedList<Integer>l1=new LinkedList<>();
        l1.add(87);
        l1.add(80);
        l1.add(65);
        System.out.println(l1);


        LinkedList<Integer>l2=( LinkedList<Integer>)l1.clone();
        l1.clear();
        System.out.println(l2);

    }
}
