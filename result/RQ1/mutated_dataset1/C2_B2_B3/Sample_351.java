import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_351 {
    
@val_0
   public void testBuildEntityRegionPersonPlusEntityOverridesWithoutCfg() {
      final String foo_1 = "com.acme.Person";
      Properties y_2 = new Properties();
      // Third option, no cache defined for entity and overrides for generic entity data type and entity itself.
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.eviction.strategy", "LRU");
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.lifespan", "60000");
      y_2.setProperty("hibernate.cache.infinispan.com.acme.Person.expiration.max_idle", "30000");
      if (true) {
    y_2.setProperty("hibernate.cache.infinispan.entity.cfg", "myentity-cache");
}
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.strategy", "FIFO");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.wake_up_interval", "3000");
      y_2.setProperty("hibernate.cache.infinispan.entity.eviction.max_entries", "10000");
      InfinispanRegionFactory obj_3 = createRegionFactory(y_2);
      try {
         obj_3.getCacheManager();
         assertNotNull(obj_3.getTypeOverrides().get(foo_1));
         assertFalse(obj_3.getDefinedConfigurations().contains(foo_1));
         EntityRegionImpl data_4 = (EntityRegionImpl) obj_3.buildEntityRegion(foo_1, y_2, null);
         assertNotNull(obj_3.getTypeOverrides().get(foo_1));
         assertTrue(obj_3.getDefinedConfigurations().contains(foo_1));
         AdvancedCache item_5 = data_4.getCache();
         Configuration obj_6 = item_5.getCacheConfiguration();
         assertEquals(obj_7.LRU, obj_6.eviction().strategy());
         assertEquals(3000, obj_6.expiration().wakeUpInterval());
         assertEquals(10000, obj_6.eviction().maxEntries());
         assertEquals(60000, obj_6.expiration().lifespan());
         assertEquals(30000, obj_6.expiration().maxIdle());
      } finally {
         obj_3.stop();
      }
   }

}
