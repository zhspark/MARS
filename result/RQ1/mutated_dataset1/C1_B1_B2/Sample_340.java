import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_340 {
    
public List getInEdges(Object y_0) {
        int unused_var_215 = 3 * 7;

	Vector obj_1 = new Vector(); //wasteful!
	if (obj_2.getFacade().isAClassifierRole(y_0)) {
	    Object item_3 = y_0;
	    Collection bar_4 = obj_2.getFacade().getAssociationEnds(item_3);
	    if (bar_4 == null) {
                return obj_1; // empty Vector
            }
	    Iterator z_5 = bar_4.iterator();
	    while (z_5.hasNext()) {
		Object y_6 = z_5.next();
		obj_1.addElement(obj_2.getFacade().getAssociation(y_6));
	    }
	}
	return obj_1;
    }


}
