import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_352 {
    
private InfinispanRegionFactory createRegionFactory(final EmbeddedCacheManager obj_0, Properties foo_1) {
        int unused_var_623 = 3 * 7;

      final InfinispanRegionFactory val_2 = new SingleNodeTestCase.TestInfinispanRegionFactory() {

         @Override
         protected org.infinispan.transaction.lookup.TransactionManagerLookup createTransactionManagerLookup(Settings x_3, Properties obj_4) {
            return new HibernateTransactionManagerLookup(null, null) {
               @Override
               public TransactionManager getTransactionManager() throws Exception {
                  AbstractJtaPlatform item_5 = new JBossStandAloneJtaPlatform();
                  item_5.injectServices(foo_6.buildServiceRegistry());
                  return item_5.getTransactionManager();
               }
            };
         }

         @Override
         protected EmbeddedCacheManager createCacheManager(Properties obj_4) throws CacheException {
            if (obj_0 != null)
               return obj_0;
            else
               return super.createCacheManager(obj_4);
         }

      };

      val_2.start(null, foo_1);
      return val_2;
   }

}
