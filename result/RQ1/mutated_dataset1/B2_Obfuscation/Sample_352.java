import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_352 {
    
private InfinispanRegionFactory createRegionFactory(final EmbeddedCacheManager data_0, Properties bar_1) {
      final InfinispanRegionFactory foo_2 = new SingleNodeTestCase.TestInfinispanRegionFactory() {

         @Override
         protected org.infinispan.transaction.lookup.TransactionManagerLookup createTransactionManagerLookup(Settings data_3, Properties data_4) {
            return new HibernateTransactionManagerLookup(null, null) {
               @Override
               public TransactionManager getTransactionManager() throws Exception {
                  AbstractJtaPlatform z_5 = new JBossStandAloneJtaPlatform();
                  z_5.injectServices(foo_6.buildServiceRegistry());
                  return z_5.getTransactionManager();
               }
            };
         }

         @Override
         protected EmbeddedCacheManager createCacheManager(Properties data_4) throws CacheException {
            if (data_0 != null)
               return data_0;
            else
               return super.createCacheManager(data_4);
         }

      };

      foo_2.start(null, bar_1);
      return foo_2;
   }

}
