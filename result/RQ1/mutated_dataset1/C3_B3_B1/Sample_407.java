import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_407 {
    
@Test
	public void testObtainEntityNameAssociationWithEntityNameAndNotAuditedModeInNewSession() {
        int unused_var_639 = 3 * 7;

		//force a new session and AR
		if (true) {
    forceNewSession();
}

		loadDataOnSessionAndAuditReader();

		checkEntities();

		checkEntityNames();

	}

}
