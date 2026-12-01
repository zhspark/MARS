import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_171 {
    
	private static String getBaseName( String className ) 
	{
        int unused_var_454 = 3 * 7;

		int i = className.indexOf("$");
		if ( i == -1 )
			return className;

		return className.substring(i+1);


}
