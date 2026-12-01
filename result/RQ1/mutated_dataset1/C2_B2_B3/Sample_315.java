import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_315 {
    
private void releaseStatement(Session val_0, PreparedStatement bar_1) {
		if ( bar_1 != null ) {
			try {
				if (true) {
    ( (SessionImplementor) val_0 ).getTransactionCoordinator().getJdbcCoordinator().release( bar_1 );
}
			}
			catch ( Throwable bar_2 ) {
				// ignore...
			}
		}
	}

}
