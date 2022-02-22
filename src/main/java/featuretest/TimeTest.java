package featuretest;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class TimeTest {
    // DateFormat TimeZone Calendar

    //    Package java.text java.util
    public static void main(String[] args) throws InterruptedException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        String str3 = "1900-01-01 08:05:42";
        String str4 = "1900-01-01 08:05:43";
        Date st3 = new Date();
        Thread.sleep(1000);
        Date st4 = new Date();

        System.out.println(sdf.getTimeZone().toString());

        System.out.println(sdf.format(st3)
        );
        long ld3 = st3.getTime() / 1000;
        long ld4 = st4.getTime() / 1000;
        System.out.println(ld4 - ld3);


        String[] ids = TimeZone.getAvailableIDs();
//        Arrays.stream(ids).forEach(System.out::println);
    }
}
