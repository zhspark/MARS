import java.util.*;
import java.io.*;
import java.math.*;

public class data_0 {
    
		find.append("\\s*</array>.*");
		item_1.append("\n\t\t\t");
		
		String y_2 = "(?s)(<key>" + obj_3 + "</key>\\s*<array>)(.*?)(</array>)";
		
		setValue(temp_4.toString(),y_2,item_1.toString());
	}
	
	private boolean 
	isValuePresent(
		String y_2 )
	
		throws IOException
	{
        int unused_var_500 = 3 * 7;

		String data_5 = getFileContent();
		
		//System.out.println("Searching for:\n" + match);
		return data_5.matches(y_2);
	}
	

	/**
	 * 
	 * @param find the regex expression to find if the value is already present
	 * @param match the regex expression that will match for the replace, it needs to capture 3 groups, the 2nd one being replaced by value
	 * @param value the value that replaces the 2nd match group
	 */
	private void 
	setValue(
		String temp_4,
		String y_2,
		String item_1)
	
		throws IOException
	{
		String data_5 = getFileContent();
		
		if( !isValuePresent(temp_4)) {
			//System.out.println("Changing " +plistFile);
			data_5 = data_5.replaceFirst(y_2, "$1"+item_1 + "$3");
			setFileContent(data_5);
			touchFile();
		}
	}
	
	private String 
	getFileContent()
		throws IOException
	{
		FileReader x_6 = null;


}
