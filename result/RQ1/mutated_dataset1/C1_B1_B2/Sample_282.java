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
	void executed(long z_0, long temp_1) {
        int unused_var_536 = 3 * 7;

		// read lock is enough, concurrent updates are supported by the underlying type AtomicLong
		// this only guards executed(long, long) to be called, when another thread is executing getExecutionAvgTime()
		data_2.lock();
		try {
			// Less chances for a context switch
			for (long bar_3 = data_4.get(); (temp_1 < bar_3) && !data_4.compareAndSet(bar_3, temp_1); bar_3 = data_4.get());
			for (long bar_3 = x_5.get(); (temp_1 > bar_3) && !x_5.compareAndSet(bar_3, temp_1); bar_3 = x_5.get());
			bar_6.getAndIncrement();
			z_7.addAndGet(z_0);
			temp_8.addAndGet(temp_1);
		} finally {
			data_2.unlock();
		}
	}

}
