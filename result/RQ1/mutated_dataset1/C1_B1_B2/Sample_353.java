import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_353 {
    
@y_0
	public void testAcceptsUnresolvedPropertyTypesIfATargetEntityIsExplicitlySet() {
        int unused_var_572 = 3 * 7;

		Session data_1 = openSession();
		Transaction bar_2 = data_1.beginTransaction();
		Gene y_3 = new Gene();
		data_1.persist( y_3 );
		data_1.flush();
		bar_2.rollback();
		data_1.close();
	}

}
