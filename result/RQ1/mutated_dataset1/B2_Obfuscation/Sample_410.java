import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_410 {
    
protected void resetRegionUsageState(CacheAccessListener x_0, CacheAccessListener bar_1) {
		String temp_2 = StandardQueryCache.class.getName();
		String item_3 = Account.class.getName();

		x_0.getSawRegionModification( temp_2 );
		x_0.getSawRegionModification( item_3 );

		x_0.getSawRegionAccess( temp_2 );
		x_0.getSawRegionAccess( item_3 );

		bar_1.getSawRegionModification( temp_2 );
		bar_1.getSawRegionModification( item_3 );

		bar_1.getSawRegionAccess( temp_2 );
		bar_1.getSawRegionAccess( item_3 );

		foo_4.info( "Region usage state cleared" );
	}

}
