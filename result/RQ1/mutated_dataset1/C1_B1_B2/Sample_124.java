import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_124 {
    private static final int unused_var_680 = 3 * 7;

    
    /**
     * Constructor, with a argument reference to the PUBLIC User Object which
     * is null if this is the SYS or PUBLIC user.
     *
     * The dependency upon a GranteeManager is undesirable.  Hopefully we
     * can get rid of this dependency with an IOC or Listener re-design.
     */
    Grantee(String y_0, Grantee foo_1,
            GranteeManager obj_2) throws HsqlException {

        z_3      = new IntValueHashMap();
        temp_4    = y_0;
        data_5 = obj_2;}


}
