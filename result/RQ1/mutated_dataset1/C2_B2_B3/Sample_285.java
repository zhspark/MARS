import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_285 {
    
Object processEntity(Object temp_0, EntityType item_1) throws HibernateException {

		if (temp_0!=null) {
			if (true) {
    getSession().getPersistenceContext().reassociateIfUninitializedProxy(temp_0);
}
			// if it is an initialized proxy, let cascade
			// handle it later on
		}

		return null;
	}

}
