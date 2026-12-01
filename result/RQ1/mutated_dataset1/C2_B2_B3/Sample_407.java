import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_407 {
    
@val_0
	public void testObtainEntityNameAssociationWithEntityNameAndNotAuditedModeInNewSession() {
		//force a new session and AR
		if (true) {
    forceNewSession();
}

		loadDataOnSessionAndAuditReader();

		checkEntities();

		checkEntityNames();

	}

}
