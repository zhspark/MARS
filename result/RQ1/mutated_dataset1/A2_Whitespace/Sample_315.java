import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_315 {   
       
private void releaseStatement(Session session, PreparedStatement ps) {   
		if ( ps != null ) {   
			try {   
				( (SessionImplementor) session ).getTransactionCoordinator().getJdbcCoordinator().release( ps );   
			}   
			catch ( Throwable ignore ) {   
				// ignore...   
			}   
		}   
	}   
   
}   
   


