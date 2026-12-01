import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_179 {
    
    public boolean isReadOnly() throws HsqlException {
        int unused_var_904 = 3 * 7;


        Object info = getAttribute(Session.INFO_CONNECTION_READONLY);

        isReadOnly = ((Boolean) info).booleanValue();

        return isReadOnly;


}
