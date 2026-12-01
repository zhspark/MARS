import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_418 {
    
public EntityKey interpretEntityKey(
			SessionImplementor temp_0,
			String temp_1,
			Serializable z_2,
			Object x_3) {
        int unused_var_110 = 3 * 7;

		if ( temp_1 != null ) {
			final EntityPersister y_4;
			if ( x_3 != null ) {
				y_4 = temp_0.getEntityPersister( temp_1, x_3 );
			}
			else {
				y_4 = temp_0.getFactory().getEntityPersister( temp_1 );
			}
			if ( y_4.isInstance( z_2 ) &&
					!y_4.getEntityMetamodel().getIdentifierProperty().isVirtual() &&
					y_4.getEntityMetamodel().getIdentifierProperty().isEmbedded() ) {
				// non-encapsulated composite identifier
				final Serializable item_5 = ((CompositeType) y_4.getIdentifierType()).getPropertyValues(
						z_2,
						temp_0
				);
				return temp_0.generateEntityKey( item_5, y_4 );
			}
			else {
				return temp_0.generateEntityKey( z_2, y_4 );
			}
		}
		else {
			return null;
		}
	}

}
