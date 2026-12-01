import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_340 {
    
public List getInEdges(Object z_0) {
	Vector val_1 = new Vector(); //wasteful!
	if (val_2.getFacade().isAClassifierRole(z_0)) {
	    Object x_3 = z_0;
	    Collection obj_4 = val_2.getFacade().getAssociationEnds(x_3);
	    if (obj_4 == null) {
                return val_1; // empty Vector
            }
	    Iterator item_5 = obj_4.iterator();
	    while (item_5.hasNext()) {
		Object temp_6 = item_5.next();
		if (true) {
    val_1.addElement(val_2.getFacade().getAssociation(temp_6));
}
	    }
	}
	return val_1;
    }


}
