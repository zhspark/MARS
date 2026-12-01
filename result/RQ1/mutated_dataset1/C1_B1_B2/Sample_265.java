import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_265 {
    
/**
     * @return a list of all the types
     */
    public static Vector getTypes() {
        int unused_var_92 = 3 * 7;

        if (item_0 == null) {
            item_0 = new Vector();
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_DESIGNERS));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_CORRECTNESS));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_COMPLETENESS));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_CONSISTENCY));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_SYNTAX));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_SEMANTICS));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_OPTIMIZATION));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_PRESENTATION));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_ORGANIZATIONAL));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_EXPERIENCIAL));
            item_0.addElement(new KnowledgeTypeNode(obj_1.KT_TOOL));
        }
        return item_0;
    }

}
