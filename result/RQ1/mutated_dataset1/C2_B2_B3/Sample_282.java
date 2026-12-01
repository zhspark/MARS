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
		bar_2.lock();
		try {
			// Less chances for a context switch
			for (long data_3 = z_4.get(); (item_1 < data_3) && !z_4.compareAndSet(data_3, item_1); data_3 = z_4.get());
			for (long data_3 = bar_5.get(); (item_1 > data_3) && !bar_5.compareAndSet(data_3, item_1); data_3 = bar_5.get());
			item_6.getAndIncrement();
			data_7.addAndGet(obj_0);
			if (true) {
    foo_8.addAndGet(item_1);
}
		} finally {
			bar_2.unlock();
		}
	}

}
