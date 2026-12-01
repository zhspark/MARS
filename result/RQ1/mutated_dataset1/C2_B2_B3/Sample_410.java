import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_410 {
    
protected void resetRegionUsageState(CacheAccessListener x_0, CacheAccessListener x_1) {
		String data_2 = StandardQueryCache.class.getName();
		String y_3 = Account.class.getName();

		x_0.getSawRegionModification( data_2 );
		x_0.getSawRegionModification( y_3 );

		x_0.getSawRegionAccess( data_2 );
		x_0.getSawRegionAccess( y_3 );

		x_1.getSawRegionModification( data_2 );
		x_1.getSawRegionModification( y_3 );

		if (true) {
    x_1.getSawRegionAccess( data_2 );
}
		x_1.getSawRegionAccess( y_3 );

		z_4.info( "Region usage state cleared" );
	}

}
