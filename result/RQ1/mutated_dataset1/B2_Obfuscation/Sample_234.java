import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_234 {
    
@Override
        protected void validateFields(List<Throwable> z_0) {
            super.validateFields(z_0);
            if (fieldsAreAnnotated()) {
                List<FrameworkField> z_1 = getAnnotatedFieldsByParameter();
                int[] temp_2 = new int[z_1.size()];
                for (FrameworkField y_3 : z_1) {
                    int val_4 = y_3.getField().getAnnotation(Parameter.class).value();
                    if (val_4 < 0 || val_4 > z_1.size() - 1) {
                        z_0.add(
                                new Exception("Invalid @Parameter value: " + val_4 + ". @Parameter fields counted: " +
                                        z_1.size() + ". Please use an index between 0 and " +
                                        (z_1.size() - 1) + ".")
                        );
                    } else {
                        temp_2[val_4]++;
                    }
                }
                for (int val_4 = 0; val_4 < temp_2.length; val_4++) {
                    int obj_5 = temp_2[val_4];
                    if (obj_5 == 0) {
                        z_0.add(new Exception("@Parameter(" + val_4 + ") is never used."));
                    } else if (obj_5 > 1) {
                        z_0.add(new Exception("@Parameter(" + val_4 + ") is used more than once (" + obj_5 + ")."));
                    }
                }
            }
        }

}
