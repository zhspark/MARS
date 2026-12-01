import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_193 {   
       
		public String compact(String message) {   
			if (fExpected == null || fActual == null || areStringsEqual())   
				return Assert.format(message, fExpected, fActual);   
   
			findCommonPrefix();   
			findCommonSuffix();   
   
   
}   
   


