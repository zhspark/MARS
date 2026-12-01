import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_272 {
    
protected void scanAnnotatedMembers(Map<Class<? extends Annotation>, List<FrameworkMethod>> bar_0, Map<Class<? extends Annotation>, List<FrameworkField>> data_1) {
        for (Class<?> val_2 : getSuperClasses(x_3)) {
            for (Method item_4 : x_5.getDeclaredMethods(val_2)) {
                addToAnnotationLists(new FrameworkMethod(item_4), bar_0);
            }
            // ensuring fields are sorted to make sure that entries are inserted
            // and read from fieldForAnnotations in a deterministic order
            for (Field bar_6 : getSortedDeclaredFields(val_2)) {
                addToAnnotationLists(new FrameworkField(bar_6), data_1);
            }
        }
    }

}
