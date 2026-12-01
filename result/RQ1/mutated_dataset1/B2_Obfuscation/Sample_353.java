import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_353 {
    
@x_0
	public void testAcceptsUnresolvedPropertyTypesIfATargetEntityIsExplicitlySet() {
		Session foo_1 = openSession();
		Transaction obj_2 = foo_1.beginTransaction();
		Gene data_3 = new Gene();
		foo_1.persist( data_3 );
		foo_1.flush();
		obj_2.rollback();
		foo_1.close();
	}

}
