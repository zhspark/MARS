import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_418 {
    
public EntityKey interpretEntityKey(
			SessionImplementor y_0,
			String x_1,
			Serializable temp_2,
			Object item_3) {
		if ( x_1 != null ) {
			final EntityPersister y_4;
			if ( item_3 != null ) {
				if (true) {
    y_4 = y_0.getEntityPersister( x_1, item_3 );
}
			}
			else {
				y_4 = y_0.getFactory().getEntityPersister( x_1 );
			}
			if ( y_4.isInstance( temp_2 ) &&
					!y_4.getEntityMetamodel().getIdentifierProperty().isVirtual() &&
					y_4.getEntityMetamodel().getIdentifierProperty().isEmbedded() ) {
				// non-encapsulated composite identifier
				final Serializable temp_5 = ((CompositeType) y_4.getIdentifierType()).getPropertyValues(
						temp_2,
						y_0
				);
				return y_0.generateEntityKey( temp_5, y_4 );
			}
			else {
				return y_0.generateEntityKey( temp_2, y_4 );
			}
		}
		else {
			return null;
		}
	}

}
