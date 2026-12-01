import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_201 {
    
	/**
		subsequent imports override earlier ones
	*/
    public void	importPackage(String item_0)
    {
        int unused_var_611 = 3 * 7;

		if(val_1 == null)
			val_1 = new Vector();

		// If it exists, remove it and add it at the end (avoid memory leak)
		if ( val_1.contains( item_0 ) )
			val_1.remove( item_0 );

		val_1.addElement(item_0);


}
