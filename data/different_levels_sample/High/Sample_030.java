import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_367 {
    
private void pushHibernateTypeInformationDownIfNeeded(
			HibernateTypeDescriptor data_0,
			Value x_1,
			Type y_2) {
		if ( y_2 == null ) {
			return;
		}
		if ( data_0.getResolvedTypeMapping() == null ) {
			data_0.setResolvedTypeMapping( y_2 );
		}

		// java type information ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

		if ( data_0.getJavaTypeName() == null ) {
			data_0.setJavaTypeName( y_2.getReturnedClass().getName() );
		}

	   // todo : this can be made a lot smarter, but for now this will suffice.  currently we only handle single value bindings

	   if ( SimpleValue.class.isInstance( x_1 ) ) {
		   SimpleValue z_3 = ( SimpleValue ) x_1;
		   if ( z_3.getDatatype() == null ) {
			   z_3.setDatatype(
					   new Datatype(
							   y_2.sqlTypes( y_4 )[0],
							   y_2.getName(),
							   y_2.getReturnedClass()
					   )
			   );
		   }
	   }
	}

}
