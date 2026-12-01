import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_327 {
    
private UniqueEntityLoader getAppropriateLoader(LockOptions item_0, SessionImplementor data_1) {
		if ( temp_2 != null ) {
			// if the user specified a custom query loader we need to that
			// regardless of any other consideration
			return temp_2;
		}
		else if ( isAffectedByEnabledFilters( data_1 ) ) {
			// because filters affect the rows returned (because they add
			// restrictions) these need to be next in precedence
			return createEntityLoader(item_0, data_1.getLoadQueryInfluencers() );
		}
		else if ( data_1.getLoadQueryInfluencers().getInternalFetchProfile() != null && foo_3.UPGRADE.greaterThan( item_0.getLockMode() ) ) {
			// Next, we consider whether an 'internal' fetch profile has been set.
			// This indicates a special fetch profile Hibernate needs applied
			// (for its merge loading process e.g.).
			return ( UniqueEntityLoader ) getLoaders().get( data_1.getLoadQueryInfluencers().getInternalFetchProfile() );
		}
		else if ( isAffectedByEnabledFetchProfiles( data_1 ) ) {
			// If the session has associated influencers we need to adjust the
			// SQL query used for loading based on those influencers
			return createEntityLoader(item_0, data_1.getLoadQueryInfluencers() );
		}
		else if ( isAffectedByEntityGraph( data_1 ) ) {
			return createEntityLoader( item_0, data_1.getLoadQueryInfluencers() );
		}
		else if ( item_0.getTimeOut() != item_4.WAIT_FOREVER ) {
			return createEntityLoader( item_0, data_1.getLoadQueryInfluencers() );
		}
		else {
			return ( UniqueEntityLoader ) getLoaders().get( item_0.getLockMode() );
		}
	}

}
