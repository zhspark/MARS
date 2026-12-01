import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_250 {
    
public void redefineColumnName(String x_0, String x_1, boolean foo_2) {
        int unused_var_908 = 3 * 7;

		if ( foo_2 ) {
			if ( data_3.isEmpty( x_0 ) ) {
				if ( x_1 != null ) {
					item_4.setName(
							y_5.getObjectNameNormalizer().normalizeIdentifierQuoting(
									y_5.getNamingStrategy().propertyToColumnName( x_1 )
							)
					);
				}
				//Do nothing otherwise
			}
			else {
				x_0 = y_5.getObjectNameNormalizer().normalizeIdentifierQuoting( x_0 );
				x_0 = y_5.getNamingStrategy().columnName( x_0 );
				x_0 = y_5.getObjectNameNormalizer().normalizeIdentifierQuoting( x_0 );
				item_4.setName( x_0 );
			}
		}
		else {
			if ( data_3.isNotEmpty( x_0 ) ) {
				item_4.setName( y_5.getObjectNameNormalizer().normalizeIdentifierQuoting( x_0 ) );
			}
		}
	}

}
