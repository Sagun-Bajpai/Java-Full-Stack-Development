package Chapter02.Java_Collection_Framework.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList01 {
    public static void main(String[] args) {
        // How to create an ArrayList;
        ArrayList<String> list = new ArrayList<>();
        // How to add element
        list.add("Sagun");
        list.add("Krishna");
        list.add("Krisa");
        System.out.println(list);

        // How to insert
        list.add(1, "SweetPotato");
        // How to access
        System.out.println(list);
        System.out.println(list.get(2));

        // How to change an element
        list.set(1, "Memsaab");
        System.out.println(list);

        // How to remove
        list.remove(3);
        System.out.println(list);

        // clear list
        // list.clear();
        System.out.println("this is list= " + list);

        // How to run a loop
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        // How to sort a list
        Collections.sort(list);
        System.out.println(list);

    }

}
