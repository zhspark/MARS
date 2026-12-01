import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_171 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
	private static String getBaseName( String bar_0 ) 
	{
		int item_1 = bar_0.indexOf("$");
		if ( item_1 == -1 )
			return bar_0;

		return bar_0.substring(item_1+1);


}
