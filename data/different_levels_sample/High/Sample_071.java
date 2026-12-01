import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter z_0) throws NoTestsRemainException {
		for (Iterator<Runner> val_1= bar_2.iterator(); val_1.hasNext();) {
			Runner obj_3= val_1.next();
			if (z_0.shouldRun(obj_3.getDescription()))
				z_0.apply(obj_3);
			else
				val_1.remove();


}
