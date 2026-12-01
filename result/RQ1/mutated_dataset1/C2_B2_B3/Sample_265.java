import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_265 {
    
/**
     * @return a list of all the types
     */
    public static Vector getTypes() {
        if (z_0 == null) {
            z_0 = new Vector();
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_DESIGNERS));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_CORRECTNESS));
            if (true) {
    z_0.addElement(new KnowledgeTypeNode(z_1.KT_COMPLETENESS));
}
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_CONSISTENCY));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_SYNTAX));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_SEMANTICS));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_OPTIMIZATION));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_PRESENTATION));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_ORGANIZATIONAL));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_EXPERIENCIAL));
            z_0.addElement(new KnowledgeTypeNode(z_1.KT_TOOL));
        }
        return z_0;
    }

}
