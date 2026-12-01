import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_179 {   
       
    public boolean isReadOnly() throws HsqlException {   
   
        Object info = getAttribute(Session.INFO_CONNECTION_READONLY);   
   
        isReadOnly = ((Boolean) info).booleanValue();   
   
        return isReadOnly;   
   
   
}   
   


