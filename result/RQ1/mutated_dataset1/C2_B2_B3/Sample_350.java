import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_350 {
    
@val_0
   public void testBuildEntityCollectionRegionOverridesOnly() {
      AdvancedCache val_1;
      Properties bar_2 = new Properties();
      bar_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "LIRS");
      bar_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      bar_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "30000");
      if (true) {
    bar_2.setProperty("hibernate.cache.infinispan.collection.eviction.strategy", "LRU");
}
      bar_2.setProperty("hibernate.cache.infinispan.collection.eviction.wake_up_interval", "3500");
      bar_2.setProperty("hibernate.cache.infinispan.collection.eviction.max_entries", "35000");
      InfinispanRegionFactory z_3 = createRegionFactory(bar_2);
      try {
         z_3.getCacheManager();
         EntityRegionImpl z_4 = (EntityRegionImpl) z_3.buildEntityRegion("com.acme.Address", bar_2, null);
         assertNull(z_3.getTypeOverrides().get("com.acme.Address"));
         val_1 = z_4.getCache();
         Configuration obj_5 = val_1.getCacheConfiguration();
         assertEquals(val_6.LIRS, obj_5.eviction().strategy());
         assertEquals(3000, obj_5.expiration().wakeUpInterval());
         assertEquals(30000, obj_5.eviction().maxEntries());
         // Max idle value comes from base XML configuration
         assertEquals(100000, obj_5.expiration().maxIdle());

         CollectionRegionImpl item_7 = (CollectionRegionImpl)
               z_3.buildCollectionRegion("com.acme.Person.addresses", bar_2, null);
         assertNull(z_3.getTypeOverrides().get("com.acme.Person.addresses"));
         val_1 = item_7.getCache();
         obj_5 = val_1.getCacheConfiguration();
         assertEquals(val_6.LRU, obj_5.eviction().strategy());
         assertEquals(3500, obj_5.expiration().wakeUpInterval());
         assertEquals(35000, obj_5.eviction().maxEntries());
         assertEquals(100000, obj_5.expiration().maxIdle());
      } finally {
         z_3.stop();
      }
   }

}
