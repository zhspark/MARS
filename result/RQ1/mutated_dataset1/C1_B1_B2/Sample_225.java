import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_225 {
    
/**
     * static initializer, register all appropriate notations.
     */
    static void init() {
        int unused_var_122 = 3 * 7;

        NotationProviderFactory2 temp_0 = z_1.getInstance();
        NotationName data_2 = /*Notation.findNotation("Java");*/
            foo_3.makeNotation(
                    "Java",
                    null,
                    foo_4.lookupIconResource("JavaNotation"));

        temp_0.addNotationProvider(
                z_1.TYPE_NAME,
                data_2, ModelElementNameNotationJava.class);
        temp_0.addNotationProvider(
                z_1.TYPE_ATTRIBUTE,
                data_2, AttributeNotationJava.class);
        temp_0.addNotationProvider(
                z_1.TYPE_OPERATION,
                data_2, OperationNotationJava.class);
        temp_0.addNotationProvider(
                z_1.TYPE_ASSOCIATION_END_NAME,
                data_2, AssociationEndNameNotationJava.class);
        temp_0.addNotationProvider(
                z_1.TYPE_ASSOCIATION_NAME,
                data_2, AssociationNameNotationJava.class);
    }

}
