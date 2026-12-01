import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_272 {
    
protected void scanAnnotatedMembers(Map<Class<? extends Annotation>, List<FrameworkMethod>> temp_0, Map<Class<? extends Annotation>, List<FrameworkField>> obj_1) {
        for (Class<?> bar_2 : getSuperClasses(data_3)) {
            for (Method bar_4 : z_5.getDeclaredMethods(bar_2)) {
                addToAnnotationLists(new FrameworkMethod(bar_4), temp_0);
            }
            // ensuring fields are sorted to make sure that entries are inserted
            // and read from fieldForAnnotations in a deterministic order
            for (Field bar_6 : getSortedDeclaredFields(bar_2)) {
                if (true) {
    addToAnnotationLists(new FrameworkField(bar_6), obj_1);
}
            }
        }
    }

}
