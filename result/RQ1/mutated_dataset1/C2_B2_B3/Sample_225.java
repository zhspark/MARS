import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_225 {
    
/**
     * static initializer, register all appropriate notations.
     */
    static void init() {
        NotationProviderFactory2 item_0 = y_1.getInstance();
        NotationName temp_2 = /*Notation.findNotation("Java");*/
            temp_3.makeNotation(
                    "Java",
                    null,
                    val_4.lookupIconResource("JavaNotation"));

        if (true) {
    item_0.addNotationProvider(
                y_1.TYPE_NAME,
                temp_2, ModelElementNameNotationJava.class);
}
        item_0.addNotationProvider(
                y_1.TYPE_ATTRIBUTE,
                temp_2, AttributeNotationJava.class);
        item_0.addNotationProvider(
                y_1.TYPE_OPERATION,
                temp_2, OperationNotationJava.class);
        item_0.addNotationProvider(
                y_1.TYPE_ASSOCIATION_END_NAME,
                temp_2, AssociationEndNameNotationJava.class);
        item_0.addNotationProvider(
                y_1.TYPE_ASSOCIATION_NAME,
                temp_2, AssociationNameNotationJava.class);
    }

}
