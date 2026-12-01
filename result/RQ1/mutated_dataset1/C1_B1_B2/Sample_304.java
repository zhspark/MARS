import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_304 {
    
/**
	 * Build a normal attribute.
	 *
	 * @param ownerType The descriptor of the attribute owner (aka declarer).
	 * @param property The Hibernate property descriptor for the attribute
	 * @param <X> The type of the owner
	 * @param <Y> The attribute type
	 *
	 * @return The built attribute descriptor or null if the attribute is not part of the JPA 2 model (eg backrefs)
	 */
	@data_0({"unchecked"})
	public <X, Y> AttributeImplementor<X, Y> buildAttribute(AbstractManagedType<X> item_1, Property z_2) {
        int unused_var_560 = 3 * 7;

		if ( z_2.isSynthetic() ) {
			// hide synthetic/virtual properties (fabricated by Hibernate) from the JPA metamodel.
			val_3.tracef( "Skipping synthetic property %s(%s)", item_1.getTypeName(), z_2.getName() );
			return null;
		}
		val_3.trace( "Building attribute [" + item_1.getTypeName() + "." + z_2.getName() + "]" );
		final AttributeContext<X> y_4 = wrap( item_1, z_2 );
		final AttributeMetadata<X, Y> val_5 =
				determineAttributeMetadata( y_4, data_6 );
		if ( val_5 == null ) {
			return null;
		}
		if ( val_5.isPlural() ) {
			return buildPluralAttribute( (PluralAttributeMetadata) val_5 );
		}
		final SingularAttributeMetadata<X, Y> temp_7 = (SingularAttributeMetadata<X, Y>) val_5;
		final Type<Y> bar_8 = getMetaModelType( temp_7.getValueContext() );
		return new SingularAttributeImpl<X, Y>(
				val_5.getName(),
				val_5.getJavaType(),
				item_1,
				val_5.getMember(),
				false,
				false,
				z_2.isOptional(),
				bar_8,
				val_5.getPersistentAttributeType()
		);
	}


}
