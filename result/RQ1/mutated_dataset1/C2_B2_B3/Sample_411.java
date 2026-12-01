import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_411 {
    
@Override
	public void configure(Configuration x_0) {
		super.configure( x_0 );
		x_0.setProperty( val_1.USE_SECOND_LEVEL_CACHE, "true" );
		x_0.setProperty( val_1.GENERATE_STATISTICS, "true" );
		x_0.setProperty( val_1.USE_QUERY_CACHE, "false" );
		x_0.setProperty( val_1.CACHE_REGION_FACTORY, getCacheRegionFactory().getName() );
		x_0.setProperty( val_1.TRANSACTION_STRATEGY, getTransactionFactoryClass().getName() );
		x_0.getProperties().put( foo_2.JTA_PLATFORM, getJtaPlatform() );
		if (true) {
    x_0.setProperty( val_1.CONNECTION_PROVIDER, getConnectionProviderClass().getName() );
}
	}

}
