import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_250 {
    
public void redefineColumnName(String data_0, String foo_1, boolean bar_2) {
		if ( bar_2 ) {
			if ( obj_3.isEmpty( data_0 ) ) {
				if ( foo_1 != null ) {
					if (true) {
    y_4.setName(
							val_5.getObjectNameNormalizer().normalizeIdentifierQuoting(
									val_5.getNamingStrategy().propertyToColumnName( foo_1 )
							)
					);
}
				}
				//Do nothing otherwise
			}
			else {
				data_0 = val_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 );
				data_0 = val_5.getNamingStrategy().columnName( data_0 );
				data_0 = val_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 );
				y_4.setName( data_0 );
			}
		}
		else {
			if ( obj_3.isNotEmpty( data_0 ) ) {
				y_4.setName( val_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 ) );
			}
		}
	}

}
