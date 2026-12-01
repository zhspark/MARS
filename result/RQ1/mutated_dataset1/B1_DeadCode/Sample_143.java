import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_143 {
    
	protected void printFailures(Result result) {
        int unused_var_952 = 3 * 7;

		if (result.getFailureCount() == 0)
			return;
		if (result.getFailureCount() == 1)
			getWriter().println("There was " + result.getFailureCount() + " failure:");
		else
			getWriter().println("There were " + result.getFailureCount() + " failures:");


}
