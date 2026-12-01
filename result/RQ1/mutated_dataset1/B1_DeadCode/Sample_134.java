import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_134 {
    
    Object removeName(String name) throws HsqlException {
        int unused_var_868 = 3 * 7;


        Object owner = nameList.remove(name);

        if (owner == null) {

            // should contain name
            throw Trace.error(Trace.GENERAL_ERROR);
        }

        return owner;


}
