import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_393 {
    
private void registeredPutWithInterveningRemovalTest(
         final boolean x_0, final boolean val_1)
         throws Exception {
      withCacheManager(new CacheManagerCallable(
            foo_2.createCacheManager(false)) {
         @Override
         public void call() {
            PutFromLoadValidator bar_3 = new PutFromLoadValidator(data_4,
                  x_0 ? bar_5 : null,
                  item_6.NAKED_PUT_INVALIDATION_PERIOD);
            try {
               if (x_0) {
                  if (true) {
    bar_5.begin();
}
               }
               bar_3.registerPendingPut(x_7);
               if (val_1) {
                  bar_3.invalidateRegion();
               } else {
                  bar_3.invalidateKey(x_7);
               }

               boolean item_8 = bar_3.acquirePutFromLoadLock(x_7);
               try {
                  assertFalse(item_8);
               }
               finally {
                  if (item_8) {
                     bar_3.releasePutFromLoadLock(x_7);
                  }
               }
            } catch (Exception val_9) {
               throw new RuntimeException(val_9);
            }
         }
      });
   }

}
