import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session bar_0, PreparedStatement temp_1) {
		if ( temp_1 != null ) {
			try {
				( (SessionImplementor) bar_0 ).getTransactionCoordinator().getJdbcCoordinator().release( temp_1 );
			}
			catch ( Throwable val_2 ) {
				// ignore...
			}
		}
	}

}
