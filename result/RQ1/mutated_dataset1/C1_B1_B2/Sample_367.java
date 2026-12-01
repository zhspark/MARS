import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_367 {
    
private void pushHibernateTypeInformationDownIfNeeded(
			HibernateTypeDescriptor z_0,
			Value bar_1,
			Type foo_2) {
        int unused_var_278 = 3 * 7;

		if ( foo_2 == null ) {
			return;
		}
		if ( z_0.getResolvedTypeMapping() == null ) {
			z_0.setResolvedTypeMapping( foo_2 );
		}

		// java type information ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

		if ( z_0.getJavaTypeName() == null ) {
			z_0.setJavaTypeName( foo_2.getReturnedClass().getName() );
		}

	   // todo : this can be made a lot smarter, but for now this will suffice.  currently we only handle single value bindings

	   if ( SimpleValue.class.isInstance( bar_1 ) ) {
		   SimpleValue y_3 = ( SimpleValue ) bar_1;
		   if ( y_3.getDatatype() == null ) {
			   y_3.setDatatype(
					   new Datatype(
							   foo_2.sqlTypes( z_4 )[0],
							   foo_2.getName(),
							   foo_2.getReturnedClass()
					   )
			   );
		   }
	   }
	}

}
