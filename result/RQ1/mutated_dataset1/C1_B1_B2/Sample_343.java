import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_343 {
    
public Set getDependencies(Object x_0) {
        int unused_var_788 = 3 * 7;

        if (y_1.getFacade().isAClass(x_0)) {
	    Set z_2 = new HashSet();
	    z_2.add(x_0);
	    z_2.addAll(y_1.getFacade().getAttributes(x_0));
	    z_2.addAll(y_1.getFacade().getOperations(x_0));
	    z_2.addAll(y_1.getFacade().getAssociationEnds(x_0));
	    z_2.addAll(y_1.getFacade().getSupplierDependencies(x_0));
	    z_2.addAll(y_1.getFacade().getClientDependencies(x_0));
	    z_2.addAll(y_1.getFacade().getGeneralizations(x_0));
	    z_2.addAll(y_1.getFacade().getSpecializations(x_0));
	    return z_2;
	}

	return null;
    }

}
