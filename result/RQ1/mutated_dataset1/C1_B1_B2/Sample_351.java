import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_351 {
    
@val_0
   public void testBuildEntityRegionPersonPlusEntityOverridesWithoutCfg() {
        int unused_var_299 = 3 * 7;

      final String data_1 = "com.acme.Person";
      Properties y_2 = new Properties();
      // Third option, no cache defined for entity and overrides for generic entity data type and entity itself.
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.eviction.strategy", "LRU");
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.lifespan", "60000");
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.max_idle", "30000");
      y_2.setProperty("hibernate.cache.infinispan.entity.cfg", "myentity-cache");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "FIFO");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "10000");
      InfinispanRegionFactory z_3 = createRegionFactory(y_2);
      try {
         z_3.getCacheManager();
         assertNotNull(z_3.getTypeOverrides().get(data_1));
         assertFalse(z_3.getDefinedConfigurations().contains(data_1));
         EntityRegionImpl bar_4 = (EntityRegionImpl) z_3.buildEntityRegion(data_1, y_2, null);
         assertNotNull(z_3.getTypeOverrides().get(data_1));
         assertTrue(z_3.getDefinedConfigurations().contains(data_1));
         AdvancedCache foo_5 = bar_4.getCache();
         Configuration obj_6 = foo_5.getCacheConfiguration();
         assertEquals(x_7.LRU, obj_6.eviction().strategy());
         assertEquals(3000, obj_6.expiration().wakeUpInterval());
         assertEquals(10000, obj_6.eviction().maxEntries());
         assertEquals(60000, obj_6.expiration().lifespan());
         assertEquals(30000, obj_6.expiration().maxIdle());
      } finally {
         z_3.stop();
      }
   }

}
