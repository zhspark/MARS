import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_143 {
    
	protected void printFailures(Result z_0) {
		if (z_0.getFailureCount() == 0)
			return;
		if (z_0.getFailureCount() == 1)
			if (true) {
    getWriter().println("There was " + z_0.getFailureCount() + " failure:");
}
		else
			getWriter().println("There were " + z_0.getFailureCount() + " failures:");


}
