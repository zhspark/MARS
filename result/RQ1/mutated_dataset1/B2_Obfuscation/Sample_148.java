import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter y_0) throws NoTestsRemainException {
		for (Iterator<Runner> bar_1= data_2.iterator(); bar_1.hasNext();) {
			Runner data_3= bar_1.next();
			if (y_0.shouldRun(data_3.getDescription()))
				y_0.apply(data_3);
			else
				bar_1.remove();


}
