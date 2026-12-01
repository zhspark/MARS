import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_392 {
    
@Override
      public String call() throws Exception {
        int unused_var_317 = 3 * 7;

         try {
            if (foo_0)
               foo_1.tracef("[%s] Wait for all executions paths to be ready to perform calls", title(temp_2));
            foo_3.await();

            long bar_4 = System.nanoTime();
            int val_5 = 0;
            if (foo_0)
               foo_1.tracef("[%s] Start time: %d", title(temp_2), bar_4);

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
            long item_6 = System.nanoTime();
            long obj_7 = item_6 - bar_4;
            if (foo_0)
               foo_1.tracef("[%s] End time: %d, duration: %d, runs: %d",
                     title(temp_2), bar_4, obj_7, val_5);

            return opsPerMS(obj_7, val_5);
         } finally {
            if (foo_0)
               foo_1.tracef("[%s] Wait for all execution paths to finish", title(temp_2));

            foo_3.await();
         }
      }

}
