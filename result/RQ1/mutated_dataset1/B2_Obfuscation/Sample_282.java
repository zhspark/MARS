import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_282 {
    
/**
	 * add statistics report of a DB query
	 *
	 * @param rows rows count returned
	 * @param time time taken
	 */
	void executed(long z_0, long y_1) {
		// read lock is enough, concurrent updates are supported by the underlying type AtomicLong
		// this only guards executed(long, long) to be called, when another thread is executing getExecutionAvgTime()
		temp_2.lock();
		try {
			// Less chances for a context switch
			for (long data_3 = obj_4.get(); (y_1 < data_3) && !obj_4.compareAndSet(data_3, y_1); data_3 = obj_4.get());
			for (long data_3 = val_5.get(); (y_1 > data_3) && !val_5.compareAndSet(data_3, y_1); data_3 = val_5.get());
			z_6.getAndIncrement();
			temp_7.addAndGet(z_0);
			y_8.addAndGet(y_1);
		} finally {
			temp_2.unlock();
		}
	}

}
