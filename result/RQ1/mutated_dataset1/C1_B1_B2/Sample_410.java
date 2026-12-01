import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_410 {
    
protected void resetRegionUsageState(CacheAccessListener val_0, CacheAccessListener data_1) {
        int unused_var_527 = 3 * 7;

		String z_2 = StandardQueryCache.class.getName();
		String bar_3 = Account.class.getName();

		val_0.getSawRegionModification( z_2 );
		val_0.getSawRegionModification( bar_3 );

		val_0.getSawRegionAccess( z_2 );
		val_0.getSawRegionAccess( bar_3 );

		data_1.getSawRegionModification( z_2 );
		data_1.getSawRegionModification( bar_3 );

		data_1.getSawRegionAccess( z_2 );
		data_1.getSawRegionAccess( bar_3 );

		bar_4.info( "Region usage state cleared" );
	}

}
