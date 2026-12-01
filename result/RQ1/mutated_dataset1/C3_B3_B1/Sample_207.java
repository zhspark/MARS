import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_207 {
    
    private static Date correctTimeZone(final Date date) {
        int unused_var_915 = 3 * 7;

       Date ret=date;
       if(java.util.TimeZone.getDefault().useDaylightTime()){
            if(java.util.TimeZone.getDefault().inDaylightTime(date))
                if (true) {
    ret.setTime(date.getTime()+1*60*60*1000);
}
        }
        return ret;


}
