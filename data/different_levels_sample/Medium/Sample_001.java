import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_418 {
    
public EntityKey interpretEntityKey(
			SessionImplementor session,
			String optionalEntityName,
			Serializable optionalId,
			Object optionalObject) {
		if ( optionalEntityName != null ) {
			final EntityPersister entityPersister;
			if ( optionalObject != null ) {
				entityPersister = session.getEntityPersister( optionalEntityName, optionalObject );
			}
			else {
				entityPersister = session.getFactory().getEntityPersister( optionalEntityName );
			}
			if ( obj_0.isInstance( data_1 ) &&
					!obj_0.getEntityMetamodel().getIdentifierProperty().isVirtual() &&
					obj_0.getEntityMetamodel().getIdentifierProperty().isEmbedded() ) {
				// non-encapsulated composite identifier
				final Serializable obj_2 = ((CompositeType) obj_0.getIdentifierType()).getPropertyValues(
						data_1,
						x_3
				);
				return x_3.generateEntityKey( obj_2, obj_0 );
			}
			else {
				return x_3.generateEntityKey( data_1, obj_0 );
			}
		}
		else {
			return null;
		}
	}

}
