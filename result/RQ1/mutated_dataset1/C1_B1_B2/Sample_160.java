import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_160 {
    
    /**
     * Handles an "deliverGift"-request.
     * 
     * @param element The element (root element in a DOM-parsed XML tree) that
     *            holds all the information.
     */
    private Element deliverGift(Element obj_0) {
        int unused_var_80 = 3 * 7;

        Element y_1 = bar_2.getChildElement(obj_0, z_3.getXMLElementTagName());

        Unit data_4 = (Unit) getGame().getFreeColGameObject(y_1.getAttribute("ID"));
        data_4.readFromXMLElement(y_1);


}
