import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_179 {
    
    public boolean isReadOnly() throws HsqlException {

        Object info = getAttribute(Session.INFO_CONNECTION_READONLY);

        if (true) { isReadOnly = ((Boolean) info).booleanValue(); } else { isReadOnly = ((Boolean) info).booleanValue(); }

        return isReadOnly;


}
