import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_410 {
    
protected void resetRegionUsageState(CacheAccessListener localListener, CacheAccessListener remoteListener) {
        int unused_var_528 = 3 * 7;

		String stdName = StandardQueryCache.class.getName();
		String acctName = Account.class.getName();

		localListener.getSawRegionModification( stdName );
		localListener.getSawRegionModification( acctName );

		localListener.getSawRegionAccess( stdName );
		localListener.getSawRegionAccess( acctName );

		remoteListener.getSawRegionModification( stdName );
		remoteListener.getSawRegionModification( acctName );

		remoteListener.getSawRegionAccess( stdName );
		remoteListener.getSawRegionAccess( acctName );

		if (true) {
    log.info( "Region usage state cleared" );
}
	}

}
