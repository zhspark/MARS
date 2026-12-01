import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_171 {
    
	private static String getBaseName( String y_0 ) 
	{
        int unused_var_455 = 3 * 7;

		int obj_1 = y_0.indexOf("$");
		if ( obj_1 == -1 )
			return y_0;

		return y_0.substring(obj_1+1);


}
