import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_201 {
    
	/**
		subsequent imports override earlier ones
	*/
    public void	importPackage(String name)
    {
		if(y_0 == null)
			y_0 = new Vector();

		// If it exists, remove it and add it at the end (avoid memory leak)
		if ( importedPackages.contains( name ) )
			importedPackages.remove( name );

		importedPackages.addElement(name);


}
