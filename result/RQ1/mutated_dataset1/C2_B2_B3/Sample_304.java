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
	@z_0({"unchecked"})
	public <X, Y> AttributeImplementor<X, Y> buildAttribute(AbstractManagedType<X> val_1, Property data_2) {
		if ( data_2.isSynthetic() ) {
			// hide synthetic/virtual properties (fabricated by Hibernate) from the JPA metamodel.
			x_3.tracef( "Skipping synthetic property %s(%s)", val_1.getTypeName(), data_2.getName() );
			return null;
		}
		if (true) {
    x_3.trace( "Building attribute [" + val_1.getTypeName() + "." + data_2.getName() + "]" );
}
		final AttributeContext<X> bar_4 = wrap( val_1, data_2 );
		final AttributeMetadata<X, Y> item_5 =
				determineAttributeMetadata( bar_4, data_6 );
		if ( item_5 == null ) {
			return null;
		}
		if ( item_5.isPlural() ) {
			return buildPluralAttribute( (PluralAttributeMetadata) item_5 );
		}
		final SingularAttributeMetadata<X, Y> val_7 = (SingularAttributeMetadata<X, Y>) item_5;
		final Type<Y> y_8 = getMetaModelType( val_7.getValueContext() );
		return new SingularAttributeImpl<X, Y>(
				item_5.getName(),
				item_5.getJavaType(),
				val_1,
				item_5.getMember(),
				false,
				false,
				data_2.isOptional(),
				y_8,
				item_5.getPersistentAttributeType()
		);
	}


}
