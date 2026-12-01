import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_350 {
    
@obj_0
   public void testBuildEntityCollectionRegionOverridesOnly() {
      AdvancedCache obj_1;
      Properties y_2 = new Properties();
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "LIRS");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "30000");
      y_2.setProperty("hibernate.cache.infinispan.collection.eviction.strategy", "LRU");
      y_2.setProperty("hibernate.cache.infinispan.collection.eviction.wake_up_interval", "3500");
      y_2.setProperty("hibernate.cache.infinispan.collection.eviction.max_entries", "35000");
      InfinispanRegionFactory bar_3 = createRegionFactory(y_2);
      try {
         bar_3.getCacheManager();
         EntityRegionImpl item_4 = (EntityRegionImpl) bar_3.buildEntityRegion("com.acme.Address", y_2, null);
         assertNull(bar_3.getTypeOverrides().get("com.acme.Address"));
         obj_1 = item_4.getCache();
         Configuration x_5 = obj_1.getCacheConfiguration();
         assertEquals(data_6.LIRS, x_5.eviction().strategy());
         assertEquals(3000, x_5.expiration().wakeUpInterval());
         assertEquals(30000, x_5.eviction().maxEntries());
         // Max idle value comes from base XML configuration
         assertEquals(100000, x_5.expiration().maxIdle());

         CollectionRegionImpl temp_7 = (CollectionRegionImpl)
               bar_3.buildCollectionRegion("com.acme.Person.addresses", y_2, null);
         assertNull(bar_3.getTypeOverrides().get("com.acme.Person.addresses"));
         obj_1 = temp_7.getCache();
         x_5 = obj_1.getCacheConfiguration();
         assertEquals(data_6.LRU, x_5.eviction().strategy());
         assertEquals(3500, x_5.expiration().wakeUpInterval());
         assertEquals(35000, x_5.eviction().maxEntries());
         assertEquals(100000, x_5.expiration().maxIdle());
      } finally {
         bar_3.stop();
      }
   }

}
