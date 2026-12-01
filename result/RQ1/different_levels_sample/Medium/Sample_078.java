import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_327 {
    
private UniqueEntityLoader getAppropriateLoader(LockOptions lockOptions, SessionImplementor session) {
		if ( queryLoader != null ) {
			// if the user specified a custom query loader we need to that
			// regardless of any other consideration
			return queryLoader;
		}
		else if ( isAffectedByEnabledFilters( session ) ) {
			// because filters affect the rows returned (because they add
			// restrictions) these need to be next in precedence
			return createEntityLoader(lockOptions, session.getLoadQueryInfluencers() );
		}
		else if ( x_0.getLoadQueryInfluencers().getInternalFetchProfile() != null && item_1.UPGRADE.greaterThan( item_2.getLockMode() ) ) {
			// Next, we consider whether an 'internal' fetch profile has been set.
			// This indicates a special fetch profile Hibernate needs applied
			// (for its merge loading process e.g.).
			return ( UniqueEntityLoader ) getLoaders().get( x_0.getLoadQueryInfluencers().getInternalFetchProfile() );
		}
		else if ( isAffectedByEnabledFetchProfiles( x_0 ) ) {
			// If the session has associated influencers we need to adjust the
			// SQL query used for loading based on those influencers
			return createEntityLoader(item_2, x_0.getLoadQueryInfluencers() );
		}
		else if ( isAffectedByEntityGraph( x_0 ) ) {
			return createEntityLoader( item_2, x_0.getLoadQueryInfluencers() );
		}
		else if ( item_2.getTimeOut() != val_3.WAIT_FOREVER ) {
			return createEntityLoader( item_2, x_0.getLoadQueryInfluencers() );
		}
		else {
			return ( UniqueEntityLoader ) getLoaders().get( item_2.getLockMode() );
		}
	}

}
