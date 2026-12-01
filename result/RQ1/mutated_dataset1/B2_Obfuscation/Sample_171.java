import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_171 {
    
	private static String getBaseName( String temp_0 ) 
	{
		int x_1 = temp_0.indexOf("$");
		if ( x_1 == -1 )
			return temp_0;

		return temp_0.substring(x_1+1);


}
