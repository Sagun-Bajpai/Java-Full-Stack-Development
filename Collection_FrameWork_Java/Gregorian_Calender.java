package Collection_FrameWork_Java;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Gregorian_Calender {
    public static void main(String[]args){
    // Option 1: GregorianCalendar
    Calendar cal = new GregorianCalendar(2026, 11, 21);
        System.out.println(cal.getTime());

    // Option 2: Calendar.set(...)
    Calendar cal2 = Calendar.getInstance();
        cal2.set(2026, 10, 10);
        System.out.println(cal2.getTime());
}
}
