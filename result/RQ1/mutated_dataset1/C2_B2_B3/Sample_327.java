import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_327 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
private UniqueEntityLoader getAppropriateLoader(LockOptions obj_0, SessionImplementor bar_1) {
		if ( foo_2 != null ) {
			// if the user specified a custom query loader we need to that
			// regardless of any other consideration
			return foo_2;
		}
		else if ( isAffectedByEnabledFilters( bar_1 ) ) {
			// because filters affect the rows returned (because they add
			// restrictions) these need to be next in precedence
			return createEntityLoader(obj_0, bar_1.getLoadQueryInfluencers() );
		}
		else if ( bar_1.getLoadQueryInfluencers().getInternalFetchProfile() != null && val_3.UPGRADE.greaterThan( obj_0.getLockMode() ) ) {
			// Next, we consider whether an 'internal' fetch profile has been set.
			// This indicates a special fetch profile Hibernate needs applied
			// (for its merge loading process e.g.).
			return ( UniqueEntityLoader ) getLoaders().get( bar_1.getLoadQueryInfluencers().getInternalFetchProfile() );
		}
		else if ( isAffectedByEnabledFetchProfiles( bar_1 ) ) {
			// If the session has associated influencers we need to adjust the
			// SQL query used for loading based on those influencers
			return createEntityLoader(obj_0, bar_1.getLoadQueryInfluencers() );
		}
		else if ( isAffectedByEntityGraph( bar_1 ) ) {
			return createEntityLoader( obj_0, bar_1.getLoadQueryInfluencers() );
		}
		else if ( obj_0.getTimeOut() != item_4.WAIT_FOREVER ) {
			return createEntityLoader( obj_0, bar_1.getLoadQueryInfluencers() );
		}
		else {
			return ( UniqueEntityLoader ) getLoaders().get( obj_0.getLockMode() );
		}
	}

}
