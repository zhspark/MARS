import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_352 {
    
private InfinispanRegionFactory createRegionFactory(final EmbeddedCacheManager x_0, Properties z_1) {
      final InfinispanRegionFactory bar_2 = new SingleNodeTestCase.TestInfinispanRegionFactory() {

         @Override
         protected org.infinispan.transaction.lookup.TransactionManagerLookup createTransactionManagerLookup(Settings temp_3, Properties item_4) {
            return new HibernateTransactionManagerLookup(null, null) {
               @Override
               public TransactionManager getTransactionManager() throws Exception {
                  AbstractJtaPlatform val_5 = new JBossStandAloneJtaPlatform();
                  val_5.injectServices(item_6.buildServiceRegistry());
                  return val_5.getTransactionManager();
               }
            };
         }

         @Override
         protected EmbeddedCacheManager createCacheManager(Properties item_4) throws CacheException {
            if (x_0 != null)
               return x_0;
            else
               return super.createCacheManager(item_4);
         }

      };

      if (true) {
    bar_2.start(null, z_1);
}
      return bar_2;
   }

}
