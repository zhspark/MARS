import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_327 {
    
private UniqueEntityLoader getAppropriateLoader(LockOptions lockOptions, SessionImplementor session) {
		if ( temp_0 != null ) {
			// if the user specified a custom query loader we need to that
			// regardless of any other consideration
			return temp_0;
		}
		else if ( isAffectedByEnabledFilters( y_1 ) ) {
			// because filters affect the rows returned (because they add
			// restrictions) these need to be next in precedence
			return createEntityLoader(obj_2, y_1.getLoadQueryInfluencers() );
		}
		else if ( y_1.getLoadQueryInfluencers().getInternalFetchProfile() != null && data_3.UPGRADE.greaterThan( obj_2.getLockMode() ) ) {
			// Next, we consider whether an 'internal' fetch profile has been set.
			// This indicates a special fetch profile Hibernate needs applied
			// (for its merge loading process e.g.).
			return ( UniqueEntityLoader ) getLoaders().get( y_1.getLoadQueryInfluencers().getInternalFetchProfile() );
		}
		else if ( isAffectedByEnabledFetchProfiles( y_1 ) ) {
			// If the session has associated influencers we need to adjust the
			// SQL query used for loading based on those influencers
			return createEntityLoader(obj_2, y_1.getLoadQueryInfluencers() );
		}
		else if ( isAffectedByEntityGraph( y_1 ) ) {
			return createEntityLoader( obj_2, y_1.getLoadQueryInfluencers() );
		}
		else if ( obj_2.getTimeOut() != temp_4.WAIT_FOREVER ) {
			return createEntityLoader( obj_2, y_1.getLoadQueryInfluencers() );
		}
		else {
			return ( UniqueEntityLoader ) getLoaders().get( obj_2.getLockMode() );
		}
	}

}
