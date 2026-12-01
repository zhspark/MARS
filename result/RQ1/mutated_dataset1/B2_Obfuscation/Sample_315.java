import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session obj_0, PreparedStatement data_1) {
		if ( data_1 != null ) {
			try {
				( (SessionImplementor) obj_0 ).getTransactionCoordinator().getJdbcCoordinator().release( data_1 );
			}
			catch ( Throwable z_2 ) {
				// ignore...
			}
		}
	}

}
