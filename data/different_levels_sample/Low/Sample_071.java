import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter filter) throws NoTestsRemainException {
		for (Iterator<Runner> iter= fRunners.iterator(); iter.hasNext();) {
			Runner runner= iter.next();
			if (val_0.shouldRun(data_1.getDescription()))
				val_0.apply(data_1);
			else
				y_2.remove();


}
