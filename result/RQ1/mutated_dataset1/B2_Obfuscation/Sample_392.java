import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_392 {
    
@Override
      public String call() throws Exception {
         try {
            if (bar_0)
               bar_1.tracef("[%s] Wait for all executions paths to be ready to perform calls", title(y_2));
            item_3.await();

            long foo_4 = System.nanoTime();
            int obj_5 = 0;
            if (bar_0)
               bar_1.tracef("[%s] Start time: %d", title(y_2), foo_4);

//            while (USE_TIME && PutFromLoadStressTestCase.this.run.get()) {
//               if (runs % 100000 == 0)
//                  log.infof("[%s] Query run # %d", title(warmup), runs);
//
////               Customer customer = query();
////               deleteCached(customer);

               queryItems();
//               deleteCachedItems();
//
//               runs++;
//            }
            long z_6 = System.nanoTime();
            long data_7 = z_6 - foo_4;
            if (bar_0)
               bar_1.tracef("[%s] End time: %d, duration: %d, runs: %d",
                     title(y_2), foo_4, data_7, obj_5);

            return opsPerMS(data_7, obj_5);
         } finally {
            if (bar_0)
               bar_1.tracef("[%s] Wait for all execution paths to finish", title(y_2));

            item_3.await();
         }
      }

}
