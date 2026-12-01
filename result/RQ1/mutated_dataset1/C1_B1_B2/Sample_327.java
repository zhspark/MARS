import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_327 {
    
private UniqueEntityLoader getAppropriateLoader(LockOptions bar_0, SessionImplementor z_1) {
        int unused_var_428 = 3 * 7;

		if ( bar_2 != null ) {
			// if the user specified a custom query loader we need to that
			// regardless of any other consideration
			return bar_2;
		}
		else if ( isAffectedByEnabledFilters( z_1 ) ) {
			// because filters affect the rows returned (because they add
			// restrictions) these need to be next in precedence
			return createEntityLoader(bar_0, z_1.getLoadQueryInfluencers() );
		}
		else if ( z_1.getLoadQueryInfluencers().getInternalFetchProfile() != null && y_3.UPGRADE.greaterThan( bar_0.getLockMode() ) ) {
			// Next, we consider whether an 'internal' fetch profile has been set.
			// This indicates a special fetch profile Hibernate needs applied
			// (for its merge loading process e.g.).
			return ( UniqueEntityLoader ) getLoaders().get( z_1.getLoadQueryInfluencers().getInternalFetchProfile() );
		}
		else if ( isAffectedByEnabledFetchProfiles( z_1 ) ) {
			// If the session has associated influencers we need to adjust the
			// SQL query used for loading based on those influencers
			return createEntityLoader(bar_0, z_1.getLoadQueryInfluencers() );
		}
		else if ( isAffectedByEntityGraph( z_1 ) ) {
			return createEntityLoader( bar_0, z_1.getLoadQueryInfluencers() );
		}
		else if ( bar_0.getTimeOut() != bar_4.WAIT_FOREVER ) {
			return createEntityLoader( bar_0, z_1.getLoadQueryInfluencers() );
		}
		else {
			return ( UniqueEntityLoader ) getLoaders().get( bar_0.getLockMode() );
		}
	}

}
