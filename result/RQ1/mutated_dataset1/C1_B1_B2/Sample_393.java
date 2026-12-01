import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_393 {
    
private void registeredPutWithInterveningRemovalTest(
         final boolean data_0, final boolean x_1)
         throws Exception {
        int unused_var_368 = 3 * 7;

      withCacheManager(new CacheManagerCallable(
            foo_2.createCacheManager(false)) {
         @Override
         public void call() {
            PutFromLoadValidator item_3 = new PutFromLoadValidator(foo_4,
                  data_0 ? foo_5 : null,
                  data_6.NAKED_PUT_INVALIDATION_PERIOD);
            try {
               if (data_0) {
                  foo_5.begin();
               }
               item_3.registerPendingPut(bar_7);
               if (x_1) {
                  item_3.invalidateRegion();
               } else {
                  item_3.invalidateKey(bar_7);
               }

               boolean z_8 = item_3.acquirePutFromLoadLock(bar_7);
               try {
                  assertFalse(z_8);
               }
               finally {
                  if (z_8) {
                     item_3.releasePutFromLoadLock(bar_7);
                  }
               }
            } catch (Exception item_9) {
               throw new RuntimeException(item_9);
            }
         }
      });
   }

}
