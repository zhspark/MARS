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
	void executed(long obj_0, long item_1) {
		// read lock is enough, concurrent updates are supported by the underlying type AtomicLong
		// this only guards executed(long, long) to be called, when another thread is executing getExecutionAvgTime()
		temp_2.lock();
		try {
			// Less chances for a context switch
			for (long bar_3 = data_4.get(); (item_1 < bar_3) && !data_4.compareAndSet(bar_3, item_1); bar_3 = data_4.get());
			for (long bar_3 = val_5.get(); (item_1 > bar_3) && !val_5.compareAndSet(bar_3, item_1); bar_3 = val_5.get());
			data_6.getAndIncrement();
			bar_7.addAndGet(obj_0);
			x_8.addAndGet(item_1);
		} finally {
			temp_2.unlock();
		}
	}

}
