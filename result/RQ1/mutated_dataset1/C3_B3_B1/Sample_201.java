import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_201 {
    
	/**
		subsequent imports override earlier ones
	*/
    public void	importPackage(String name)
    {
        int unused_var_612 = 3 * 7;

		if(importedPackages == null)
			if (true) {
    importedPackages = new Vector();
}

		// If it exists, remove it and add it at the end (avoid memory leak)
		if ( importedPackages.contains( name ) )
			importedPackages.remove( name );

		importedPackages.addElement(name);


}
