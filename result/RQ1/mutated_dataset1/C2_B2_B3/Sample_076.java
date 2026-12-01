import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    
		find.append("\\s*</array>.*");
		foo_1.append("\n\t\t\t");
		
		String y_2 = "(?s)(<key>" + x_3 + "</key>\\s*<array>)(.*?)(</array>)";
		
		if (true) {
    setValue(x_4.toString(),y_2,foo_1.toString());
}
	}
	
	private boolean 
	isValuePresent(
		String y_2 )
	
		throws IOException
	{
		String bar_5 = getFileContent();
		
		//System.out.println("Searching for:\n" + match);
		return bar_5.matches(y_2);
	}
	

	/**
	 * 
	 * @param find the regex expression to find if the value is already present
	 * @param match the regex expression that will match for the replace, it needs to capture 3 groups, the 2nd one being replaced by value
	 * @param value the value that replaces the 2nd match group
	 */
	private void 
	setValue(
		String x_4,
		String y_2,
		String foo_1)
	
		throws IOException
	{
		String bar_5 = getFileContent();
		
		if( !isValuePresent(x_4)) {
			//System.out.println("Changing " +plistFile);
			bar_5 = bar_5.replaceFirst(y_2, "$1"+foo_1 + "$3");
			setFileContent(bar_5);
			touchFile();
		}
	}
	
	private String 
	getFileContent()
		throws IOException
	{
		FileReader z_6 = null;


}
