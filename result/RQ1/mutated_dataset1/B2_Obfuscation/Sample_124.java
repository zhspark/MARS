import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_124 {
    
    /**
     * Constructor, with a argument reference to the PUBLIC User Object which
     * is null if this is the SYS or PUBLIC user.
     *
     * The dependency upon a GranteeManager is undesirable.  Hopefully we
     * can get rid of this dependency with an IOC or Listener re-design.
     */
    Grantee(String foo_0, Grantee z_1,
            GranteeManager data_2) throws HsqlException {

        obj_3      = new IntValueHashMap();
        temp_4    = foo_0;
        temp_5 = data_2;}


}
