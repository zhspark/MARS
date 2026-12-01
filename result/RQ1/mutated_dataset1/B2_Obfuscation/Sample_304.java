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
	public <X, Y> AttributeImplementor<X, Y> buildAttribute(AbstractManagedType<X> z_1, Property foo_2) {
		if ( foo_2.isSynthetic() ) {
			// hide synthetic/virtual properties (fabricated by Hibernate) from the JPA metamodel.
			data_3.tracef( "Skipping synthetic property %s(%s)", z_1.getTypeName(), foo_2.getName() );
			return null;
		}
		data_3.trace( "Building attribute [" + z_1.getTypeName() + "." + foo_2.getName() + "]" );
		final AttributeContext<X> foo_4 = wrap( z_1, foo_2 );
		final AttributeMetadata<X, Y> foo_5 =
				determineAttributeMetadata( foo_4, bar_6 );
		if ( foo_5 == null ) {
			return null;
		}
		if ( foo_5.isPlural() ) {
			return buildPluralAttribute( (PluralAttributeMetadata) foo_5 );
		}
		final SingularAttributeMetadata<X, Y> foo_7 = (SingularAttributeMetadata<X, Y>) foo_5;
		final Type<Y> foo_8 = getMetaModelType( foo_7.getValueContext() );
		return new SingularAttributeImpl<X, Y>(
				foo_5.getName(),
				foo_5.getJavaType(),
				z_1,
				foo_5.getMember(),
				false,
				false,
				foo_2.isOptional(),
				foo_8,
				foo_5.getPersistentAttributeType()
		);
	}


}
