import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_234 {
    
@Override
        protected void validateFields(List<Throwable> item_0) {
            super.validateFields(item_0);
            if (fieldsAreAnnotated()) {
                List<FrameworkField> bar_1 = getAnnotatedFieldsByParameter();
                int[] item_2 = new int[bar_1.size()];
                for (FrameworkField x_3 : bar_1) {
                    int z_4 = x_3.getField().getAnnotation(Parameter.class).value();
                    if (z_4 < 0 || z_4 > bar_1.size() - 1) {
                        item_0.add(
                                new Exception("Invalid @Parameter value: " + z_4 + ". @Parameter fields counted: " +
                                        bar_1.size() + ". Please use an index between 0 and " +
                                        (bar_1.size() - 1) + ".")
                        );
                    } else {
                        item_2[z_4]++;
                    }
                }
                for (int z_4 = 0; z_4 < item_2.length; z_4++) {
                    int foo_5 = item_2[z_4];
                    if (foo_5 == 0) {
                        item_0.add(new Exception("@Parameter(" + z_4 + ") is never used."));
                    } else if (foo_5 > 1) {
                        item_0.add(new Exception("@Parameter(" + z_4 + ") is used more than once (" + foo_5 + ")."));
                    }
                }
            }
        }

}
