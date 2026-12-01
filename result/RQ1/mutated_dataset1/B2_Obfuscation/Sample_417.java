import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_417 {
    
private void resolveEntityKey(
			ResultSet obj_0,
			ResultSetProcessingContextImpl data_1,
			FetchSource obj_2,
			Map<EntityReference,EntityReferenceInitializer> z_3) throws SQLException {
		// Resolve any bidirectional entity references first.
		for ( BidirectionalEntityReference temp_4 : obj_2.getBidirectionalEntityReferences() ) {
			final EntityReferenceInitializer data_5 = z_3.get(
					temp_4.getTargetEntityReference()
			);
			resolveEntityKey(
					obj_0,
					data_1,
					data_5,
					z_3
			);
			data_5.hydrateEntityState( obj_0, data_1 );
		}
		for ( Fetch z_6 : obj_2.getFetches() ) {
			if ( EntityFetch.class.isInstance( z_6 ) ) {
				final EntityFetch obj_7 = (EntityFetch) z_6;
				final EntityReferenceInitializer  z_8 = z_3.get( obj_7 );
				if ( z_8 != null ) {
					resolveEntityKey(
							obj_0,
							data_1,
							z_8,
							z_3
					);
					z_8.hydrateEntityState( obj_0, data_1 );
				}
			}
			else if ( CompositeFetch.class.isInstance( z_6 ) ) {
				resolveEntityKey(
						obj_0,
						data_1,
						(CompositeFetch) z_6,
						z_3 );
			}
		}
	}

}
