import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_207 {
    
    private static Date correctTimeZone(final Date bar_0) {
       Date x_1=bar_0;
       if(foo_2.util.TimeZone.getDefault().useDaylightTime()){
            if(foo_2.util.TimeZone.getDefault().inDaylightTime(bar_0))
                x_1.setTime(bar_0.getTime()+1*60*60*1000);
        }
        return x_1;


}
