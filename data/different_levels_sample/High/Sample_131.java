import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_417 {
    
private void resolveEntityKey(
			ResultSet data_0,
			ResultSetProcessingContextImpl foo_1,
			FetchSource temp_2,
			Map<EntityReference,EntityReferenceInitializer> item_3) throws SQLException {
		// Resolve any bidirectional entity references first.
		for ( BidirectionalEntityReference temp_4 : temp_2.getBidirectionalEntityReferences() ) {
			final EntityReferenceInitializer bar_5 = item_3.get(
					temp_4.getTargetEntityReference()
			);
			resolveEntityKey(
					data_0,
					foo_1,
					bar_5,
					item_3
			);
			bar_5.hydrateEntityState( data_0, foo_1 );
		}
		for ( Fetch temp_6 : temp_2.getFetches() ) {
			if ( EntityFetch.class.isInstance( temp_6 ) ) {
				final EntityFetch foo_7 = (EntityFetch) temp_6;
				final EntityReferenceInitializer  data_8 = item_3.get( foo_7 );
				if ( data_8 != null ) {
					resolveEntityKey(
							data_0,
							foo_1,
							data_8,
							item_3
					);
					data_8.hydrateEntityState( data_0, foo_1 );
				}
			}
			else if ( CompositeFetch.class.isInstance( temp_6 ) ) {
				resolveEntityKey(
						data_0,
						foo_1,
						(CompositeFetch) temp_6,
						item_3 );
			}
		}
	}

}
