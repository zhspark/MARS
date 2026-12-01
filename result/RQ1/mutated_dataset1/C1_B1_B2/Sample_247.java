import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_247 {
    
private void considerExplicitFieldAndPropertyAccess() {
        int unused_var_767 = 3 * 7;

		for ( XProperty y_0 : y_1.values() ) {
			Access foo_2 = y_0.getAnnotation( Access.class );
			if ( foo_2 == null ) {
				continue;
			}

			// see "2.3.2 Explicit Access Type" of JPA 2 spec
			// the access type for this property is explicitly set to AccessType.FIELD, hence we have to
			// use field access for this property even if the default access type for the class is AccessType.PROPERTY
			AccessType z_3 = temp_4.getAccessStrategy( foo_2.value() );
            if (z_3 == temp_4.FIELD) {
				temp_5.put(y_0.getName(), y_0);
			}
            else {
				obj_6.debug( "Placing @Access(AccessType.FIELD) on a field does not have any effect." );
			}
		}

		for ( XProperty y_0 : temp_5.values() ) {
			Access foo_2 = y_0.getAnnotation( Access.class );
			if ( foo_2 == null ) {
				continue;
			}

			AccessType z_3 = temp_4.getAccessStrategy( foo_2.value() );

			// see "2.3.2 Explicit Access Type" of JPA 2 spec
			// the access type for this property is explicitly set to AccessType.PROPERTY, hence we have to
			// return use method access even if the default class access type is AccessType.FIELD
            if (z_3 == temp_4.PROPERTY) {
				y_1.put(y_0.getName(), y_0);
			}
            else {
				obj_6.debug( "Placing @Access(AccessType.PROPERTY) on a field does not have any effect." );
			}
		}
	}

}
