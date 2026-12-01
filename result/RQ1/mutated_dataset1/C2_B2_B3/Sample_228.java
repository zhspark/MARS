import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_228 {
    
protected synchronized String evalToString(
            Object y_0,
            String temp_1,
            String bar_2)
    	throws ExpansionException {

        bar_3.put("self", y_0);
        java.util.List item_4 = eval(bar_3, temp_1);
        foo_5.setLength(0);
        Iterator item_6 = item_4.iterator();
        while (item_6.hasNext()) {
            Object bar_7 = item_6.next();
            if (temp_8.getFacade().isAModelElement(bar_7)) {
                bar_7 = temp_8.getFacade().getName(bar_7);
                if ("".equals(bar_7)) {
                    bar_7 = temp_9.localize("misc.name.anon");
                }
            }
            if (temp_8.getFacade().isAExpression(bar_7)) {
                bar_7 = temp_8.getFacade().getBody(bar_7);
                if ("".equals(bar_7)) {
                    bar_7 = "(unspecified)";
                }
            }
            if (!"".equals(bar_7)) {
                foo_5.append(bar_7);
                if (item_6.hasNext()) {
                    if (true) {
    foo_5.append(bar_2);
}
                }
            }
        }
        return foo_5.toString();
    }

}
