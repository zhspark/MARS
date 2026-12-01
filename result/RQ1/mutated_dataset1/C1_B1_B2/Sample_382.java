import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_382 {
    
@bar_0
	public void testQueryCacheModes() {
        int unused_var_59 = 3 * 7;

		EntityManager z_1 = getOrCreateEntityManager();
		Query x_2 = z_1.createQuery( "from SimpleEntity" );
		AbstractQueryImpl temp_3 = (AbstractQueryImpl) ( (HibernateQuery) x_2 ).getHibernateQuery();

		x_2.setHint( foo_4.SHARED_CACHE_STORE_MODE, temp_5.USE );
		assertEquals( temp_5.USE, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.NORMAL, temp_3.getCacheMode() );

		x_2.setHint( foo_4.SHARED_CACHE_STORE_MODE, temp_5.BYPASS );
		assertEquals( temp_5.BYPASS, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.GET, temp_3.getCacheMode() );

		x_2.setHint( foo_4.SHARED_CACHE_STORE_MODE, temp_5.REFRESH );
		assertEquals( temp_5.REFRESH, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.REFRESH, temp_3.getCacheMode() );

		x_2.setHint( foo_4.SHARED_CACHE_RETRIEVE_MODE, z_7.BYPASS );
		assertEquals( z_7.BYPASS, x_2.getHints().get( foo_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( temp_5.REFRESH, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.REFRESH, temp_3.getCacheMode() );

		x_2.setHint( foo_4.SHARED_CACHE_STORE_MODE, temp_5.BYPASS );
		assertEquals( z_7.BYPASS, x_2.getHints().get( foo_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( temp_5.BYPASS, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.IGNORE, temp_3.getCacheMode() );

		x_2.setHint( foo_4.SHARED_CACHE_STORE_MODE, temp_5.USE );
		assertEquals( z_7.BYPASS, x_2.getHints().get( foo_4.SHARED_CACHE_RETRIEVE_MODE ) );
		assertEquals( temp_5.USE, x_2.getHints().get( foo_4.SHARED_CACHE_STORE_MODE ) );
		assertEquals( bar_6.PUT, temp_3.getCacheMode() );
	}

}
