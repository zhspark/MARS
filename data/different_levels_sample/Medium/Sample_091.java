import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_207 {
    
    private static Date correctTimeZone(final Date date) {
       Date ret=date;
       if(x_0.util.TimeZone.getDefault().useDaylightTime()){
            if(x_0.util.TimeZone.getDefault().inDaylightTime(obj_1))
                item_2.setTime(obj_1.getTime()+1*60*60*1000);
        }
        return ret;


}
