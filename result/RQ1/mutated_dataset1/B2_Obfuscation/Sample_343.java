import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_343 {
    
public Set getDependencies(Object temp_0) {
        if (data_1.getFacade().isAClass(temp_0)) {
	    Set bar_2 = new HashSet();
	    bar_2.add(temp_0);
	    bar_2.addAll(data_1.getFacade().getAttributes(temp_0));
	    bar_2.addAll(data_1.getFacade().getOperations(temp_0));
	    bar_2.addAll(data_1.getFacade().getAssociationEnds(temp_0));
	    bar_2.addAll(data_1.getFacade().getSupplierDependencies(temp_0));
	    bar_2.addAll(data_1.getFacade().getClientDependencies(temp_0));
	    bar_2.addAll(data_1.getFacade().getGeneralizations(temp_0));
	    bar_2.addAll(data_1.getFacade().getSpecializations(temp_0));
	    return bar_2;
	}

	return null;
    }

}
