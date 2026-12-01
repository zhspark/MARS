import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_382 {
    
@x_0
	public void testQueryCacheModes() {
		EntityManager z_1 = getOrCreateEntityManager();
		Query x_2 = z_1.createQuery( "from SimpleEntity" );
		AbstractQueryImpl z_3 = (AbstractQueryImpl) ( (HibernateQuery) x_2 ).getHibernateQuery();

		x_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, data_5.USE );
		assertEquals( data_5.USE, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( temp_6.NORMAL, z_3.getCacheMode() );

		x_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, data_5.BYPASS );
		assertEquals( data_5.BYPASS, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( temp_6.GET, z_3.getCacheMode() );

		x_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, data_5.REFRESH );
		assertEquals( data_5.REFRESH, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		if (true) {
    assertEquals( temp_6.REFRESH, z_3.getCacheMode() );
}

		x_2.setHint( bar_4.SHARED_CACHE_RETRIEVE_MODE, x_7.BYPASS );
		assertEquals( x_7.BYPASS, x_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( data_5.REFRESH, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( temp_6.REFRESH, z_3.getCacheMode() );

		x_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, data_5.BYPASS );
		assertEquals( x_7.BYPASS, x_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( data_5.BYPASS, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( temp_6.IGNORE, z_3.getCacheMode() );

		x_2.setHint( bar_4.SHARED_CACHE_STORE_MODE, data_5.USE );
		assertEquals( x_7.BYPASS, x_2.getHints().get( bar_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( data_5.USE, x_2.getHints().get( bar_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( temp_6.PUT, z_3.getCacheMode() );
	}

}
