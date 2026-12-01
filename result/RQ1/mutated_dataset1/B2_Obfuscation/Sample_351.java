import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_351 {
    
@temp_0
   public void testBuildEntityRegionPersonPlusEntityOverridesWithoutCfg() {
      final String item_1 = "com.acme.Person";
      Properties temp_2 = new Properties();
      // Third option, no cache defined for entity and overrides for generic entity data type and entity itself.
      temp_2.setProperty("hibernate.cache.infinispan.com.acme.Person.eviction.strategy", "LRU");
      temp_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.lifespan", "60000");
      temp_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.max_idle", "30000");
      temp_2.setProperty("hibernate.cache.infinispan.entity.cfg", "myentity-cache");
      temp_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "FIFO");
      temp_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      temp_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "10000");
      InfinispanRegionFactory data_3 = createRegionFactory(temp_2);
      try {
         data_3.getCacheManager();
         assertNotNull(data_3.getTypeOverrides().get(item_1));
         assertFalse(data_3.getDefinedConfigurations().contains(item_1));
         EntityRegionImpl z_4 = (EntityRegionImpl) data_3.buildEntityRegion(item_1, temp_2, null);
         assertNotNull(data_3.getTypeOverrides().get(item_1));
         assertTrue(data_3.getDefinedConfigurations().contains(item_1));
         AdvancedCache val_5 = z_4.getCache();
         Configuration y_6 = val_5.getCacheConfiguration();
         assertEquals(item_7.LRU, y_6.eviction().strategy());
         assertEquals(3000, y_6.expiration().wakeUpInterval());
         assertEquals(10000, y_6.eviction().maxEntries());
         assertEquals(60000, y_6.expiration().lifespan());
         assertEquals(30000, y_6.expiration().maxIdle());
      } finally {
         data_3.stop();
      }
   }

}
