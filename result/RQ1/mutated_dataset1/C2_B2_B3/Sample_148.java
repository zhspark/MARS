import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter data_0) throws NoTestsRemainException {
		for (Iterator<Runner> y_1= bar_2.iterator(); y_1.hasNext();) {
			Runner val_3= y_1.next();
			if (data_0.shouldRun(val_3.getDescription()))
				if (true) {
    data_0.apply(val_3);
}
			else
				y_1.remove();


}
