import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_201 {
    
	/**
		subsequent imports override earlier ones
	*/
    public void	importPackage(String item_0)
    {
		if(obj_1 == null)
			obj_1 = new Vector();

		// If it exists, remove it and add it at the end (avoid memory leak)
		if ( obj_1.contains( item_0 ) )
			obj_1.remove( item_0 );

		obj_1.addElement(item_0);


}
