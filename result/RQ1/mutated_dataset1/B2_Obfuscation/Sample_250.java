import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_250 {
    
public void redefineColumnName(String data_0, String data_1, boolean bar_2) {
		if ( bar_2 ) {
			if ( data_3.isEmpty( data_0 ) ) {
				if ( data_1 != null ) {
					bar_4.setName(
							item_5.getObjectNameNormalizer().normalizeIdentifierQuoting(
									item_5.getNamingStrategy().propertyToColumnName( data_1 )
							)
					);
				}
				//Do nothing otherwise
			}
			else {
				data_0 = item_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 );
				data_0 = item_5.getNamingStrategy().columnName( data_0 );
				data_0 = item_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 );
				bar_4.setName( data_0 );
			}
		}
		else {
			if ( data_3.isNotEmpty( data_0 ) ) {
				bar_4.setName( item_5.getObjectNameNormalizer().normalizeIdentifierQuoting( data_0 ) );
			}
		}
	}

}
