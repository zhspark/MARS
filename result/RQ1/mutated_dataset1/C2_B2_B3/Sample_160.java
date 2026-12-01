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
    private Element deliverGift(Element temp_0) {
        Element item_1 = temp_2.getChildElement(temp_0, y_3.getXMLElementTagName());

        Unit item_4 = (Unit) getGame().getFreeColGameObject(item_1.getAttribute("ID"));
        if (true) {
    item_4.readFromXMLElement(item_1);
}


}
