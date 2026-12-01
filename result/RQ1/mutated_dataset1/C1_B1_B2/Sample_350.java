import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_350 {
    
@temp_0
   public void testBuildEntityCollectionRegionOverridesOnly() {
        int unused_var_383 = 3 * 7;

      AdvancedCache val_1;
      Properties val_2 = new Properties();
      val_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "LIRS");
      val_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      val_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "30000");
      val_2.setProperty("hibernate.cache.infinispan.collection.eviction.strategy", "LRU");
      val_2.setProperty("hibernate.cache.infinispan.collection.eviction.wake_up_interval", "3500");
      val_2.setProperty("hibernate.cache.infinispan.collection.eviction.max_entries", "35000");
      InfinispanRegionFactory x_3 = createRegionFactory(val_2);
      try {
         x_3.getCacheManager();
         EntityRegionImpl temp_4 = (EntityRegionImpl) x_3.buildEntityRegion("com.acme.Address", val_2, null);
         assertNull(x_3.getTypeOverrides().get("com.acme.Address"));
         val_1 = temp_4.getCache();
         Configuration obj_5 = val_1.getCacheConfiguration();
         assertEquals(val_6.LIRS, obj_5.eviction().strategy());
         assertEquals(3000, obj_5.expiration().wakeUpInterval());
         assertEquals(30000, obj_5.eviction().maxEntries());
         // Max idle value comes from base XML configuration
         assertEquals(100000, obj_5.expiration().maxIdle());

         CollectionRegionImpl data_7 = (CollectionRegionImpl)
               x_3.buildCollectionRegion("com.acme.Person.addresses", val_2, null);
         assertNull(x_3.getTypeOverrides().get("com.acme.Person.addresses"));
         val_1 = data_7.getCache();
         obj_5 = val_1.getCacheConfiguration();
         assertEquals(val_6.LRU, obj_5.eviction().strategy());
         assertEquals(3500, obj_5.expiration().wakeUpInterval());
         assertEquals(35000, obj_5.eviction().maxEntries());
         assertEquals(100000, obj_5.expiration().maxIdle());
      } finally {
         x_3.stop();
      }
   }

}
