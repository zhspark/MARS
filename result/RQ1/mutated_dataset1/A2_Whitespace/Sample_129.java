import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_129 {   
       
    /**   
     * Returns a vector containing the URI (type + path) for all the databases.   
     */   
    public static Vector getDatabaseURIs() {   
   
        Vector   v  = new Vector();   
        Iterator it = databaseIDMap.values().iterator();   
   
        while (it.hasNext()) {   
            Database db = (Database) it.next();   
   
   
}   
   


