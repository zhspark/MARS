import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_228 {
    
protected synchronized String evalToString(
            Object x_0,
            String obj_1,
            String foo_2)
    	throws ExpansionException {

        item_3.put("self", x_0);
        java.util.List item_4 = eval(item_3, obj_1);
        x_5.setLength(0);
        Iterator foo_6 = item_4.iterator();
        while (foo_6.hasNext()) {
            Object y_7 = foo_6.next();
            if (item_8.getFacade().isAModelElement(y_7)) {
                y_7 = item_8.getFacade().getName(y_7);
                if ("".equals(y_7)) {
                    y_7 = temp_9.localize("misc.name.anon");
                }
            }
            if (item_8.getFacade().isAExpression(y_7)) {
                y_7 = item_8.getFacade().getBody(y_7);
                if ("".equals(y_7)) {
                    y_7 = "(unspecified)";
                }
            }
            if (!"".equals(y_7)) {
                x_5.append(y_7);
                if (foo_6.hasNext()) {
                    x_5.append(foo_2);
                }
            }
        }
        return x_5.toString();
    }

}
