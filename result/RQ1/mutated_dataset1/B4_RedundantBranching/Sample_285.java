import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_285 {
    
Object processEntity(Object value, EntityType entityType) throws HibernateException {

		if (value!=null) {
			if (true) { getSession().getPersistenceContext().reassociateIfUninitializedProxy(value); } else { getSession().getPersistenceContext().reassociateIfUninitializedProxy(value); }
			// if it is an initialized proxy, let cascade
			// handle it later on
		}

		return null;
	}

}
