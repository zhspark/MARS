import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_234 {
    
@Override
        protected void validateFields(List<Throwable> val_0) {
        int unused_var_248 = 3 * 7;

            super.validateFields(val_0);
            if (fieldsAreAnnotated()) {
                List<FrameworkField> obj_1 = getAnnotatedFieldsByParameter();
                int[] bar_2 = new int[obj_1.size()];
                for (FrameworkField z_3 : obj_1) {
                    int bar_4 = z_3.getField().getAnnotation(Parameter.class).value();
                    if (bar_4 < 0 || bar_4 > obj_1.size() - 1) {
                        val_0.add(
                                new Exception("Invalid @Parameter value: " + bar_4 + ". @Parameter fields counted: " +
                                        obj_1.size() + ". Please use an index between 0 and " +
                                        (obj_1.size() - 1) + ".")
                        );
                    } else {
                        bar_2[bar_4]++;
                    }
                }
                for (int bar_4 = 0; bar_4 < bar_2.length; bar_4++) {
                    int val_5 = bar_2[bar_4];
                    if (val_5 == 0) {
                        val_0.add(new Exception("@Parameter(" + bar_4 + ") is never used."));
                    } else if (val_5 > 1) {
                        val_0.add(new Exception("@Parameter(" + bar_4 + ") is used more than once (" + val_5 + ")."));
                    }
                }
            }
        }

}
