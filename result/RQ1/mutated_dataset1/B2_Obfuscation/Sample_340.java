import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_340 {
    
public List getInEdges(Object z_0) {
	Vector z_1 = new Vector(); //wasteful!
	if (z_2.getFacade().isAClassifierRole(z_0)) {
	    Object data_3 = z_0;
	    Collection item_4 = z_2.getFacade().getAssociationEnds(data_3);
	    if (item_4 == null) {
                return z_1; // empty Vector
            }
	    Iterator foo_5 = item_4.iterator();
	    while (foo_5.hasNext()) {
		Object data_6 = foo_5.next();
		z_1.addElement(z_2.getFacade().getAssociation(data_6));
	    }
	}
	return z_1;
    }


}
