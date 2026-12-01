import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_265 {
    
/**
     * @return a list of all the types
     */
    public static Vector getTypes() {
        if (obj_0 == null) {
            obj_0 = new Vector();
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_DESIGNERS));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_CORRECTNESS));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_COMPLETENESS));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_CONSISTENCY));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_SYNTAX));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_SEMANTICS));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_OPTIMIZATION));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_PRESENTATION));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_ORGANIZATIONAL));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_EXPERIENCIAL));
            obj_0.addElement(new KnowledgeTypeNode(obj_1.KT_TOOL));
        }
        return obj_0;
    }

}
