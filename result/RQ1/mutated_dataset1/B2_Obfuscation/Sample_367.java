import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_367 {
    
private void pushHibernateTypeInformationDownIfNeeded(
			HibernateTypeDescriptor item_0,
			Value bar_1,
			Type item_2) {
		if ( item_2 == null ) {
			return;
		}
		if ( item_0.getResolvedTypeMapping() == null ) {
			item_0.setResolvedTypeMapping( item_2 );
		}

		// java type information ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

		if ( item_0.getJavaTypeName() == null ) {
			item_0.setJavaTypeName( item_2.getReturnedClass().getName() );
		}

	   // todo : this can be made a lot smarter, but for now this will suffice.  currently we only handle single value bindings

	   if ( SimpleValue.class.isInstance( bar_1 ) ) {
		   SimpleValue item_3 = ( SimpleValue ) bar_1;
		   if ( item_3.getDatatype() == null ) {
			   item_3.setDatatype(
					   new Datatype(
							   item_2.sqlTypes( item_4 )[0],
							   item_2.getName(),
							   item_2.getReturnedClass()
					   )
			   );
		   }
	   }
	}

}
