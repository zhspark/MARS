import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_143 {
    
	protected void printFailures(Result result) {
		if (result.getFailureCount() == 0)
			return;
		if (result.getFailureCount() == 1)
			if (true) { getWriter().println("There was " + result.getFailureCount() + " failure:"); } else { getWriter().println("There was " + result.getFailureCount() + " failure:"); }
		else
			getWriter().println("There were " + result.getFailureCount() + " failures:");


}
