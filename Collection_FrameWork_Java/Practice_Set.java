package Collection_FrameWork_Java;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/*Q1:- Create an ArrayList and store names of 10 students inside it print it using a for-each loop.
* Q2:- Use the Date class in Java to print time in the following formate:
*      21:47:02
* Q3:- Repeat 2 using the calendar class
* Q4:- Repeat 2 using java.time ApI
* Q5:- Create a Set in Java. Try to store duplicate elements inside this Set and verify that only one instance in Stored.
* */
public class Practice_Set {
    public static void main(String[]args){
        ArrayList<String>l1=new ArrayList<>(10);
        l1.add("sagun");
        l1.add("Krishna");
        l1.add("Mohit");
        l1.add("Pakhi");
        l1.add("palak");
        l1.add("mayank");
        l1.add("Sashi");
        l1.add("Shalu");
        l1.add("Lata");
        l1.add("Sai");
       for(String list:l1){
           System.out.println(list);
       }
       Date d=new Date();
       SimpleDateFormat d1=new SimpleDateFormat("hh:mm:ss");
       System.out.println(d1.format(d));

       Calendar C=Calendar.getInstance();
       System.out.println(C.get(Calendar.HOUR_OF_DAY)+":"+C.get(Calendar.MINUTE)+":"+C.get(Calendar.SECOND));

        LocalDateTime dt=LocalDateTime.now();
        DateTimeFormatter df=DateTimeFormatter.ofPattern("H:m:s");
        String myTime=dt.format(df);
        System.out.println(myTime);


    }
}
