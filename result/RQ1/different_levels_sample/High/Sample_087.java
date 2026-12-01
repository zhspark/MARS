import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_392 {
    
@Override
      public String call() throws Exception {
         try {
            if (y_0)
               data_1.tracef("[%s] Wait for all executions paths to be ready to perform calls", title(obj_2));
            z_3.await();

            long bar_4 = System.nanoTime();
            int y_5 = 0;
            if (y_0)
               data_1.tracef("[%s] Start time: %d", title(obj_2), bar_4);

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
            long x_6 = System.nanoTime();
            long temp_7 = x_6 - bar_4;
            if (y_0)
               data_1.tracef("[%s] End time: %d, duration: %d, runs: %d",
                     title(obj_2), bar_4, temp_7, y_5);

            return opsPerMS(temp_7, y_5);
         } finally {
            if (y_0)
               data_1.tracef("[%s] Wait for all execution paths to finish", title(obj_2));

            z_3.await();
         }
      }

}
