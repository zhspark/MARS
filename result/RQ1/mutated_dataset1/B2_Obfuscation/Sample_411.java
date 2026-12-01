import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_411 {
    
@Override
	public void configure(Configuration temp_0) {
		super.configure( temp_0 );
		temp_0.setProperty( z_1.USE_SECOND_LEVEL_CACHE, "true" );
		temp_0.setProperty( z_1.GENERATE_STATISTICS, "true" );
		temp_0.setProperty( z_1.USE_QUERY_CACHE, "false" );
		temp_0.setProperty( z_1.CACHE_REGION_FACTORY, getCacheRegionFactory().getName() );
		temp_0.setProperty( z_1.TRANSACTION_STRATEGY, getTransactionFactoryClass().getName() );
		temp_0.getProperties().put( data_2.JTA_PLATFORM, getJtaPlatform() );
		temp_0.setProperty( z_1.CONNECTION_PROVIDER, getConnectionProviderClass().getName() );
	}

}
