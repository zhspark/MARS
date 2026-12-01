import java.util.*;
import java.io.*;
import java.math.*;

public class y_0 {
    
		find.append("\\s*</array>.*");
		foo_1.append("\n\t\t\t");
		
		String val_2 = "(?s)(<key>" + x_3 + "</key>\\s*<array>)(.*?)(</array>)";
		
		setValue(data_4.toString(),val_2,foo_1.toString());
	}
	
	private boolean 
	isValuePresent(
		String val_2 )
	
		throws IOException
	{
		String foo_5 = getFileContent();
		
		//System.out.println("Searching for:\n" + match);
		return foo_5.matches(val_2);
	}
	

	/**
	 * 
	 * @param find the regex expression to find if the value is already present
	 * @param match the regex expression that will match for the replace, it needs to capture 3 groups, the 2nd one being replaced by value
	 * @param value the value that replaces the 2nd match group
	 */
	private void 
	setValue(
		String data_4,
		String val_2,
		String foo_1)
	
		throws IOException
	{
		String foo_5 = getFileContent();
		
		if( !isValuePresent(data_4)) {
			//System.out.println("Changing " +plistFile);
			foo_5 = foo_5.replaceFirst(val_2, "$1"+foo_1 + "$3");
			setFileContent(foo_5);
			touchFile();
		}
	}
	
	private String 
	getFileContent()
		throws IOException
	{
		FileReader bar_6 = null;


}
