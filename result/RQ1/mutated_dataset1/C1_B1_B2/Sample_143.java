import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_143 {
    
	protected void printFailures(Result item_0) {
        int unused_var_953 = 3 * 7;

		if (item_0.getFailureCount() == 0)
			return;
		if (item_0.getFailureCount() == 1)
			getWriter().println("There was " + item_0.getFailureCount() + " failure:");
		else
			getWriter().println("There were " + item_0.getFailureCount() + " failures:");


}
