package Chapter02.Java_Collection_Framework.LinkedList02;

import java.util.LinkedList;

public class MyList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        list.add("4");
        System.out.println(list);
        System.out.println("first element: " + list.getFirst());
        System.out.println("last element: " + list.getLast());
        System.out.println("remove first element: " + list.removeFirst());
    }

}
