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
			obj_0.trace( "No entity insert actions have non-nullable, transient entity dependencies." );
		}
		else {
			final AbstractEntityInsertAction x_1 =
					bar_2.keySet().iterator().next();

			logCannotResolveNonNullableTransientDependencies( x_1.getSession() );

			final NonNullableTransientDependencies item_3 =
					bar_2.get( x_1 );
			final Object y_4 =
					item_3.getNonNullableTransientEntities().iterator().next();
			final String foo_5 =
					item_3.getNonNullableTransientPropertyPaths( y_4 ).iterator().next();

			throw new TransientPropertyValueException(
					"Not-null property references a transient value - transient instance must be saved before current operation",
					x_1.getSession().guessEntityName( y_4 ),
					x_1.getEntityName(),
					foo_5
			);
		}
	}

}
