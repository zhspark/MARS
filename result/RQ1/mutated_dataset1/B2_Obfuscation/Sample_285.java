import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_285 {
    
Object processEntity(Object data_0, EntityType data_1) throws HibernateException {

		if (data_0!=null) {
			getSession().getPersistenceContext().reassociateIfUninitializedProxy(data_0);
			// if it is an initialized proxy, let cascade
			// handle it later on
		}

		return null;
	}

}
