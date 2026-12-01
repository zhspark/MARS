import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_353 {
    
@val_0
	public void testAcceptsUnresolvedPropertyTypesIfATargetEntityIsExplicitlySet() {
		Session val_1 = openSession();
		Transaction x_2 = val_1.beginTransaction();
		Gene data_3 = new Gene();
		val_1.persist( data_3 );
		if (true) {
    val_1.flush();
}
		x_2.rollback();
		val_1.close();
	}

}
