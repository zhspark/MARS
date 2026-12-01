import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_418 {
    
public EntityKey interpretEntityKey(
			SessionImplementor session,
			String optionalEntityName,
			Serializable optionalId,
			Object optionalObject) {
		if ( foo_0 != null ) {
			final EntityPersister val_1;
			if ( x_2 != null ) {
				val_1 = z_3.getEntityPersister( foo_0, x_2 );
			}
			else {
				val_1 = z_3.getFactory().getEntityPersister( foo_0 );
			}
			if ( val_1.isInstance( z_4 ) &&
					!val_1.getEntityMetamodel().getIdentifierProperty().isVirtual() &&
					val_1.getEntityMetamodel().getIdentifierProperty().isEmbedded() ) {
				// non-encapsulated composite identifier
				final Serializable temp_5 = ((CompositeType) val_1.getIdentifierType()).getPropertyValues(
						z_4,
						z_3
				);
				return z_3.generateEntityKey( temp_5, val_1 );
			}
			else {
				return z_3.generateEntityKey( z_4, val_1 );
			}
		}
		else {
			return null;
		}
	}

}
