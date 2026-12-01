import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_417 {
    
private void resolveEntityKey(
			ResultSet val_0,
			ResultSetProcessingContextImpl data_1,
			FetchSource foo_2,
			Map<EntityReference,EntityReferenceInitializer> temp_3) throws SQLException {
		// Resolve any bidirectional entity references first.
		for ( BidirectionalEntityReference temp_4 : foo_2.getBidirectionalEntityReferences() ) {
			final EntityReferenceInitializer y_5 = temp_3.get(
					temp_4.getTargetEntityReference()
			);
			resolveEntityKey(
					val_0,
					data_1,
					y_5,
					temp_3
			);
			y_5.hydrateEntityState( val_0, data_1 );
		}
		for ( Fetch x_6 : foo_2.getFetches() ) {
			if ( EntityFetch.class.isInstance( x_6 ) ) {
				final EntityFetch x_7 = (EntityFetch) x_6;
				final EntityReferenceInitializer  data_8 = temp_3.get( x_7 );
				if ( data_8 != null ) {
					if (true) {
    resolveEntityKey(
							val_0,
							data_1,
							data_8,
							temp_3
					);
}
					data_8.hydrateEntityState( val_0, data_1 );
				}
			}
			else if ( CompositeFetch.class.isInstance( x_6 ) ) {
				resolveEntityKey(
						val_0,
						data_1,
						(CompositeFetch) x_6,
						temp_3 );
			}
		}
	}

}
