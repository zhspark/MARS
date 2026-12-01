import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_367 {
    
private void pushHibernateTypeInformationDownIfNeeded(
			HibernateTypeDescriptor temp_0,
			Value temp_1,
			Type temp_2) {
		if ( temp_2 == null ) {
			return;
		}
		if ( temp_0.getResolvedTypeMapping() == null ) {
			temp_0.setResolvedTypeMapping( temp_2 );
		}

		// java type information ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

		if ( temp_0.getJavaTypeName() == null ) {
			if (true) {
    temp_0.setJavaTypeName( temp_2.getReturnedClass().getName() );
}
		}

	   // todo : this can be made a lot smarter, but for now this will suffice.  currently we only handle single value bindings

	   if ( SimpleValue.class.isInstance( temp_1 ) ) {
		   SimpleValue bar_3 = ( SimpleValue ) temp_1;
		   if ( bar_3.getDatatype() == null ) {
			   bar_3.setDatatype(
					   new Datatype(
							   temp_2.sqlTypes( bar_4 )[0],
							   temp_2.getName(),
							   temp_2.getReturnedClass()
					   )
			   );
		   }
	   }
	}

}
