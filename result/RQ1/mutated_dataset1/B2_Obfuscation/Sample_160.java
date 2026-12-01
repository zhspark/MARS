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
    private Element deliverGift(Element x_0) {
        Element x_1 = x_2.getChildElement(x_0, item_3.getXMLElementTagName());

        Unit z_4 = (Unit) getGame().getFreeColGameObject(x_1.getAttribute("ID"));
        z_4.readFromXMLElement(x_1);


}
