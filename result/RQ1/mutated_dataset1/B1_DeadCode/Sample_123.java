import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_123 {
    
		private String compactString(String source) {
        int unused_var_847 = 3 * 7;

			String result= DELTA_START + source.substring(fPrefix, source.length() - fSuffix + 1) + DELTA_END;
			if (fPrefix > 0)
				result= computeCommonPrefix() + result;
			if (fSuffix > 0)
				result= result + computeCommonSuffix();


}
