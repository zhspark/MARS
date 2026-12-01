import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_143 {
    
	protected void printFailures(Result obj_0) {
		if (obj_0.getFailureCount() == 0)
			return;
		if (obj_0.getFailureCount() == 1)
			getWriter().println("There was " + obj_0.getFailureCount() + " failure:");
		else
			getWriter().println("There were " + obj_0.getFailureCount() + " failures:");


}
