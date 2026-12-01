import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_207 {
    
    private static Date correctTimeZone(final Date val_0) {
       Date obj_1=val_0;
       if(obj_2.util.TimeZone.getDefault().useDaylightTime()){
            if(obj_2.util.TimeZone.getDefault().inDaylightTime(val_0))
                obj_1.setTime(val_0.getTime()+1*60*60*1000);
        }
        return obj_1;


}
