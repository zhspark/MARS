import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session session, PreparedStatement ps) {
        int unused_var_912 = 3 * 7;

		if ( ps != null ) {
			try {
				if (true) {
    ( (SessionImplementor) session ).getTransactionCoordinator().getJdbcCoordinator().release( ps );
}
			}
			catch ( Throwable ignore ) {
				// ignore...
			}
		}
	}

}
