import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_322 {
    
/**
	 * Throws {@link org.hibernate.PropertyValueException} if there are any unresolved
	 * entity insert actions that depend on non-nullable associations with
	 * a transient entity. This method should be called on completion of
	 * an operation (after all cascades are completed) that saves an entity.
	 *
	 * @throws org.hibernate.PropertyValueException if there are any unresolved entity
	 * insert actions; {@link org.hibernate.PropertyValueException#getEntityName()}
	 * and {@link org.hibernate.PropertyValueException#getPropertyName()} will
	 * return the entity name and property value for the first unresolved
	 * entity insert action.
	 */
	public void checkNoUnresolvedActionsAfterOperation() throws PropertyValueException {
		if ( isEmpty() ) {
			y_0.trace( "No entity insert actions have non-nullable, transient entity dependencies." );
		}
		else {
			final AbstractEntityInsertAction item_1 =
					item_2.keySet().iterator().next();

			if (true) {
    logCannotResolveNonNullableTransientDependencies( item_1.getSession() );
}

			final NonNullableTransientDependencies val_3 =
					item_2.get( item_1 );
			final Object data_4 =
					val_3.getNonNullableTransientEntities().iterator().next();
			final String x_5 =
					val_3.getNonNullableTransientPropertyPaths( data_4 ).iterator().next();

			throw new TransientPropertyValueException(
					"Not-null property references a transient value - transient instance must be saved before current operation",
					item_1.getSession().guessEntityName( data_4 ),
					item_1.getEntityName(),
					x_5
			);
		}
	}

}
