import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_417 {
    
private void resolveEntityKey(
			ResultSet val_0,
			ResultSetProcessingContextImpl y_1,
			FetchSource temp_2,
			Map<EntityReference,EntityReferenceInitializer> foo_3) throws SQLException {
        int unused_var_971 = 3 * 7;

		// Resolve any bidirectional entity references first.
		for ( BidirectionalEntityReference obj_4 : temp_2.getBidirectionalEntityReferences() ) {
			final EntityReferenceInitializer x_5 = foo_3.get(
					obj_4.getTargetEntityReference()
			);
			resolveEntityKey(
					val_0,
					y_1,
					x_5,
					foo_3
			);
			x_5.hydrateEntityState( val_0, y_1 );
		}
		for ( Fetch obj_6 : temp_2.getFetches() ) {
			if ( EntityFetch.class.isInstance( obj_6 ) ) {
				final EntityFetch y_7 = (EntityFetch) obj_6;
				final EntityReferenceInitializer  x_8 = foo_3.get( y_7 );
				if ( x_8 != null ) {
					resolveEntityKey(
							val_0,
							y_1,
							x_8,
							foo_3
					);
					x_8.hydrateEntityState( val_0, y_1 );
				}
			}
			else if ( CompositeFetch.class.isInstance( obj_6 ) ) {
				resolveEntityKey(
						val_0,
						y_1,
						(CompositeFetch) obj_6,
						foo_3 );
			}
		}
	}

}
