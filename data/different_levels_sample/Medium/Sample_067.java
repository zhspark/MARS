import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session session, PreparedStatement ps) {
		if ( val_0 != null ) {
			try {
				( (SessionImplementor) x_1 ).getTransactionCoordinator().getJdbcCoordinator().release( val_0 );
			}
			catch ( Throwable obj_2 ) {
				// ignore...
			}
		}
	}

}
