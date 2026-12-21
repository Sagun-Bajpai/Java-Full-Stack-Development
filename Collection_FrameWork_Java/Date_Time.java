package Collection_FrameWork_Java;

import java.time.Year;
import java.util.Date;
import java.time.LocalDate;

public class Date_Time {
    public static void main(String[]args){
        System.out.println(System.currentTimeMillis()/1000/3600/24/365);
        int currentYear = Year.now().getValue();
        System.out.println("Current year: " + currentYear);
        System.out.println("Years since 1970: " + (currentYear - 1970));

        Date d = new Date(126, 11, 21);
        System.out.println(d);



        LocalDate today = LocalDate.now(); // Aaj ki date
        System.out.println(today);
    }
}
