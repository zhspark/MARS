import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_407 {   
       
@Test   
	public void testObtainEntityNameAssociationWithEntityNameAndNotAuditedModeInNewSession() {   
		//force a new session and AR   
		forceNewSession();   
   
		loadDataOnSessionAndAuditReader();   
   
		checkEntities();   
   
		checkEntityNames();   
   
	}   
   
}   
   


