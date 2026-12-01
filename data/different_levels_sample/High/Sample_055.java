import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_250 {
    
public void redefineColumnName(String foo_0, String temp_1, boolean x_2) {
		if ( x_2 ) {
			if ( data_3.isEmpty( foo_0 ) ) {
				if ( temp_1 != null ) {
					data_4.setName(
							foo_5.getObjectNameNormalizer().normalizeIdentifierQuoting(
									foo_5.getNamingStrategy().propertyToColumnName( temp_1 )
							)
					);
				}
				//Do nothing otherwise
			}
			else {
				foo_0 = foo_5.getObjectNameNormalizer().normalizeIdentifierQuoting( foo_0 );
				foo_0 = foo_5.getNamingStrategy().columnName( foo_0 );
				foo_0 = foo_5.getObjectNameNormalizer().normalizeIdentifierQuoting( foo_0 );
				data_4.setName( foo_0 );
			}
		}
		else {
			if ( data_3.isNotEmpty( foo_0 ) ) {
				data_4.setName( foo_5.getObjectNameNormalizer().normalizeIdentifierQuoting( foo_0 ) );
			}
		}
	}

}
