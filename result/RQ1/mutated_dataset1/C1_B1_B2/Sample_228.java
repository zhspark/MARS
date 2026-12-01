import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_228 {
    
protected synchronized String evalToString(
            Object foo_0,
            String bar_1,
            String bar_2)
    	throws ExpansionException {
        int unused_var_62 = 3 * 7;


        z_3.put("self", foo_0);
        java.util.List foo_4 = eval(z_3, bar_1);
        foo_5.setLength(0);
        Iterator temp_6 = foo_4.iterator();
        while (temp_6.hasNext()) {
            Object x_7 = temp_6.next();
            if (item_8.getFacade().isAModelElement(x_7)) {
                x_7 = item_8.getFacade().getName(x_7);
                if ("".equals(x_7)) {
                    x_7 = val_9.localize("misc.name.anon");
                }
            }
            if (item_8.getFacade().isAExpression(x_7)) {
                x_7 = item_8.getFacade().getBody(x_7);
                if ("".equals(x_7)) {
                    x_7 = "(unspecified)";
                }
            }
            if (!"".equals(x_7)) {
                foo_5.append(x_7);
                if (temp_6.hasNext()) {
                    foo_5.append(bar_2);
                }
            }
        }
        return foo_5.toString();
    }

}
