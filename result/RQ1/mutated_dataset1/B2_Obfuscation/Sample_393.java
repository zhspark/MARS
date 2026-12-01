import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_393 {
    
private void registeredPutWithInterveningRemovalTest(
         final boolean y_0, final boolean z_1)
         throws Exception {
      withCacheManager(new CacheManagerCallable(
            data_2.createCacheManager(false)) {
         @Override
         public void call() {
            PutFromLoadValidator y_3 = new PutFromLoadValidator(data_4,
                  y_0 ? item_5 : null,
                  data_6.NAKED_PUT_INVALIDATION_PERIOD);
            try {
               if (y_0) {
                  item_5.begin();
               }
               y_3.registerPendingPut(obj_7);
               if (z_1) {
                  y_3.invalidateRegion();
               } else {
                  y_3.invalidateKey(obj_7);
               }

               boolean item_8 = y_3.acquirePutFromLoadLock(obj_7);
               try {
                  assertFalse(item_8);
               }
               finally {
                  if (item_8) {
                     y_3.releasePutFromLoadLock(obj_7);
                  }
               }
            } catch (Exception data_9) {
               throw new RuntimeException(data_9);
            }
         }
      });
   }

}
