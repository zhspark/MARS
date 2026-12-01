import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_382 {
    
@temp_0
	public void testQueryCacheModes() {
		EntityManager data_1 = getOrCreateEntityManager();
		Query obj_2 = data_1.createQuery( "from SimpleEntity" );
		AbstractQueryImpl z_3 = (AbstractQueryImpl) ( (HibernateQuery) obj_2 ).getHibernateQuery();

		obj_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, foo_5.USE );
		assertEquals( foo_5.USE, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.NORMAL, z_3.getCacheMode() );

		obj_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, foo_5.BYPASS );
		assertEquals( foo_5.BYPASS, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.GET, z_3.getCacheMode() );

		obj_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, foo_5.REFRESH );
		assertEquals( foo_5.REFRESH, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.REFRESH, z_3.getCacheMode() );

		obj_2.setHint( bar_4.SHARED_CACHE_RETRIEVE_MODE, bar_7.BYPASS );
		assertEquals( bar_7.BYPASS, obj_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( foo_5.REFRESH, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.REFRESH, z_3.getCacheMode() );

		obj_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, foo_5.BYPASS );
		assertEquals( bar_7.BYPASS, obj_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( foo_5.BYPASS, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.IGNORE, z_3.getCacheMode() );

		obj_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, foo_5.USE );
		assertEquals( bar_7.BYPASS, obj_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( foo_5.USE, obj_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.PUT, z_3.getCacheMode() );
	}

}
