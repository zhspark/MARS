import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_272 {
    
protected void scanAnnotatedMembers(Map<Class<? extends Annotation>, List<FrameworkMethod>> data_0, Map<Class<? extends Annotation>, List<FrameworkField>> z_1) {
        int unused_var_128 = 3 * 7;

        for (Class<?> x_2 : getSuperClasses(foo_3)) {
            for (Method data_4 : z_5.getDeclaredMethods(x_2)) {
                addToAnnotationLists(new FrameworkMethod(data_4), data_0);
            }
            // ensuring fields are sorted to make sure that entries are inserted
            // and read from fieldForAnnotations in a deterministic order
            for (Field y_6 : getSortedDeclaredFields(x_2)) {
                addToAnnotationLists(new FrameworkField(y_6), z_1);
            }
        }
    }

}
