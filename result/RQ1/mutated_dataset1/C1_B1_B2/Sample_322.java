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
        int unused_var_815 = 3 * 7;

		if ( isEmpty() ) {
			val_0.trace( "No entity insert actions have non-nullable, transient entity dependencies." );
		}
		else {
			final AbstractEntityInsertAction bar_1 =
					data_2.keySet().iterator().next();

			logCannotResolveNonNullableTransientDependencies( bar_1.getSession() );

			final NonNullableTransientDependencies z_3 =
					data_2.get( bar_1 );
			final Object y_4 =
					z_3.getNonNullableTransientEntities().iterator().next();
			final String data_5 =
					z_3.getNonNullableTransientPropertyPaths( y_4 ).iterator().next();

			throw new TransientPropertyValueException(
					"Not-null property references a transient value - transient instance must be saved before current operation",
					bar_1.getSession().guessEntityName( y_4 ),
					bar_1.getEntityName(),
					data_5
			);
		}
	}

}
