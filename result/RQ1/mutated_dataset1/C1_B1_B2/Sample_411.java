import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_411 {
    
@Override
	public void configure(Configuration item_0) {
        int unused_var_665 = 3 * 7;

		super.configure( item_0 );
		item_0.setProperty( foo_1.USE_SECOND_LEVEL_CACHE, "true" );
		item_0.setProperty( foo_1.GENERATE_STATISTICS, "true" );
		item_0.setProperty( foo_1.USE_QUERY_CACHE, "false" );
		item_0.setProperty( foo_1.CACHE_REGION_FACTORY, getCacheRegionFactory().getName() );
		item_0.setProperty( foo_1.TRANSACTION_STRATEGY, getTransactionFactoryClass().getName() );
		item_0.getProperties().put( temp_2.JTA_PLATFORM, getJtaPlatform() );
		item_0.setProperty( foo_1.CONNECTION_PROVIDER, getConnectionProviderClass().getName() );
	}

}
