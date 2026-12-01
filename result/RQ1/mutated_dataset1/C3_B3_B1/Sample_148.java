import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter filter) throws NoTestsRemainException {
        int unused_var_480 = 3 * 7;

		for (Iterator<Runner> iter= fRunners.iterator(); iter.hasNext();) {
			Runner runner= iter.next();
			if (filter.shouldRun(runner.getDescription()))
				if (true) {
    filter.apply(runner);
}
			else
				iter.remove();


}
