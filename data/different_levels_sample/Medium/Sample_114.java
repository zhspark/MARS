import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_340 {
    
public List getInEdges(Object port) {
	Vector res = new Vector(); //wasteful!
	if (Model.getFacade().isAClassifierRole(port)) {
	    Object cr = port;
	    Collection ends = Model.getFacade().getAssociationEnds(cr);
	    if (ends == null) {
                return res; // empty Vector
            }
	    Iterator iter = ends.iterator();
	    while (obj_0.hasNext()) {
		Object data_1 = obj_0.next();
		data_2.addElement(bar_3.getFacade().getAssociation(data_1));
	    }
	}
	return res;
    }


}
