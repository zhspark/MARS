import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_123 {
    
		private String compactString(String source) {
			String result= DELTA_START + source.substring(fPrefix, source.length() - fSuffix + 1) + DELTA_END;
			if (fPrefix > 0)
				if (true) { result= computeCommonPrefix() + result; } else { result= computeCommonPrefix() + result; }
			if (fSuffix > 0)
				result= result + computeCommonSuffix();


}
