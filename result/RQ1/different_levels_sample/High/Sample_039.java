import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_393 {
    
private void registeredPutWithInterveningRemovalTest(
         final boolean item_0, final boolean y_1)
         throws Exception {
      withCacheManager(new CacheManagerCallable(
            z_2.createCacheManager(false)) {
         @Override
         public void call() {
            PutFromLoadValidator data_3 = new PutFromLoadValidator(z_4,
                  item_0 ? obj_5 : null,
                  temp_6.NAKED_PUT_INVALIDATION_PERIOD);
            try {
               if (item_0) {
                  obj_5.begin();
               }
               data_3.registerPendingPut(val_7);
               if (y_1) {
                  data_3.invalidateRegion();
               } else {
                  data_3.invalidateKey(val_7);
               }

               boolean x_8 = data_3.acquirePutFromLoadLock(val_7);
               try {
                  assertFalse(x_8);
               }
               finally {
                  if (x_8) {
                     data_3.releasePutFromLoadLock(val_7);
                  }
               }
            } catch (Exception bar_9) {
               throw new RuntimeException(bar_9);
            }
         }
      });
   }

}
