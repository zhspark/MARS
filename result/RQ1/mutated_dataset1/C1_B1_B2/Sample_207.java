import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_207 {
    
    private static Date correctTimeZone(final Date obj_0) {
        int unused_var_914 = 3 * 7;

       Date z_1=obj_0;
       if(foo_2.util.TimeZone.getDefault().useDaylightTime()){
            if(foo_2.util.TimeZone.getDefault().inDaylightTime(obj_0))
                z_1.setTime(obj_0.getTime()+1*60*60*1000);
        }
        return z_1;


}
