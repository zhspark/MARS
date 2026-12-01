import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_418 {
    
public EntityKey interpretEntityKey(
			SessionImplementor y_0,
			String temp_1,
			Serializable bar_2,
			Object temp_3) {
		if ( temp_1 != null ) {
			final EntityPersister item_4;
			if ( temp_3 != null ) {
				item_4 = y_0.getEntityPersister( temp_1, temp_3 );
			}
			else {
				item_4 = y_0.getFactory().getEntityPersister( temp_1 );
			}
			if ( item_4.isInstance( bar_2 ) &&
					!item_4.getEntityMetamodel().getIdentifierProperty().isVirtual() &&
					item_4.getEntityMetamodel().getIdentifierProperty().isEmbedded() ) {
				// non-encapsulated composite identifier
				final Serializable val_5 = ((CompositeType) item_4.getIdentifierType()).getPropertyValues(
						bar_2,
						y_0
				);
				return y_0.generateEntityKey( val_5, item_4 );
			}
			else {
				return y_0.generateEntityKey( bar_2, item_4 );
			}
		}
		else {
			return null;
		}
	}

}
