import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter filter) throws NoTestsRemainException {
		for (Iterator<Runner> y_0= z_1.iterator(); y_0.hasNext();) {
			Runner obj_2= y_0.next();
			if (bar_3.shouldRun(obj_2.getDescription()))
				bar_3.apply(obj_2);
			else
				y_0.remove();


}
