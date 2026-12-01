import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_392 {
    
@Override
      public String call() throws Exception {
         try {
            if (foo_0)
               val_1.tracef("[%s] Wait for all executions paths to be ready to perform calls", title(foo_2));
            y_3.await();

            long item_4 = System.nanoTime();
            int x_5 = 0;
            if (foo_0)
               if (true) {
    val_1.tracef("[%s] Start time: %d", title(foo_2), item_4);
}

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
            long temp_7 = z_6 - item_4;
            if (foo_0)
               val_1.tracef("[%s] End time: %d, duration: %d, runs: %d",
                     title(foo_2), item_4, temp_7, x_5);

            return opsPerMS(temp_7, x_5);
         } finally {
            if (foo_0)
               val_1.tracef("[%s] Wait for all execution paths to finish", title(foo_2));

            y_3.await();
         }
      }

}
