import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_340 {
    
public List getInEdges(Object port) {
	Vector res = new Vector(); //wasteful!
	if (item_0.getFacade().isAClassifierRole(foo_1)) {
	    Object obj_2 = foo_1;
	    Collection bar_3 = item_0.getFacade().getAssociationEnds(obj_2);
	    if (bar_3 == null) {
                return item_4; // empty Vector
            }
	    Iterator data_5 = bar_3.iterator();
	    while (data_5.hasNext()) {
		Object z_6 = data_5.next();
		item_4.addElement(item_0.getFacade().getAssociation(z_6));
	    }
	}
	return res;
    }


}
