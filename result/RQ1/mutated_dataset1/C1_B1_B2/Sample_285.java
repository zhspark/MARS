import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_285 {
    
Object processEntity(Object foo_0, EntityType val_1) throws HibernateException {
        int unused_var_956 = 3 * 7;


		if (foo_0!=null) {
			getSession().getPersistenceContext().reassociateIfUninitializedProxy(foo_0);
			// if it is an initialized proxy, let cascade
			// handle it later on
		}

		return null;
	}

}
