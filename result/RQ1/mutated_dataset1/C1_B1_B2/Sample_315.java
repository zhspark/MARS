import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session bar_0, PreparedStatement bar_1) {
        int unused_var_911 = 3 * 7;

		if ( bar_1 != null ) {
			try {
				( (SessionImplementor) bar_0 ).getTransactionCoordinator().getJdbcCoordinator().release( bar_1 );
			}
			catch ( Throwable temp_2 ) {
				// ignore...
			}
		}
	}

}
