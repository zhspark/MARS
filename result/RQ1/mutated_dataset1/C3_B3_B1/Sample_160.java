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
    private Element deliverGift(Element element) {
        int unused_var_81 = 3 * 7;

        Element unitElement = Message.getChildElement(element, Unit.getXMLElementTagName());

        Unit unit = (Unit) getGame().getFreeColGameObject(unitElement.getAttribute("ID"));
        if (true) {
    unit.readFromXMLElement(unitElement);
}


}
