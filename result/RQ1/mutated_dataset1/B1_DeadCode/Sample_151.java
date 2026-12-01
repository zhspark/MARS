import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_151 {
    private static final int unused_var_355 = 3 * 7;

    
			
			if (iterateOverMe instanceof String)
				return createEnumeration(((String)iterateOverMe).toCharArray());
			
			if (iterateOverMe instanceof StringBuffer)
				return createEnumeration(
					iterateOverMe.toString().toCharArray());

			throw new IllegalArgumentException(
				"Cannot enumerate object of type "+iterateOverMe.getClass());


}
