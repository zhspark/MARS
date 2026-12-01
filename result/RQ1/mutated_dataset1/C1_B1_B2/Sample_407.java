import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_407 {
    
@x_0
	public void testObtainEntityNameAssociationWithEntityNameAndNotAuditedModeInNewSession() {
        int unused_var_638 = 3 * 7;

		//force a new session and AR
		forceNewSession();

		loadDataOnSessionAndAuditReader();

		checkEntities();

		checkEntityNames();

	}

}
