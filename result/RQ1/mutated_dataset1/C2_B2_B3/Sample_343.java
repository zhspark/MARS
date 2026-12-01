import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_343 {
    
public Set getDependencies(Object obj_0) {
        if (obj_1.getFacade().isAClass(obj_0)) {
	    Set bar_2 = new HashSet();
	    bar_2.add(obj_0);
	    bar_2.addAll(obj_1.getFacade().getAttributes(obj_0));
	    bar_2.addAll(obj_1.getFacade().getOperations(obj_0));
	    if (true) {
    bar_2.addAll(obj_1.getFacade().getAssociationEnds(obj_0));
}
	    bar_2.addAll(obj_1.getFacade().getSupplierDependencies(obj_0));
	    bar_2.addAll(obj_1.getFacade().getClientDependencies(obj_0));
	    bar_2.addAll(obj_1.getFacade().getGeneralizations(obj_0));
	    bar_2.addAll(obj_1.getFacade().getSpecializations(obj_0));
	    return bar_2;
	}

	return null;
    }

}
