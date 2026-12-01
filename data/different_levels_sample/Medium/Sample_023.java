import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_234 {
    
@Override
        protected void validateFields(List<Throwable> errors) {
            super.validateFields(errors);
            if (fieldsAreAnnotated()) {
                List<FrameworkField> annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
                int[] usedIndices = new int[annotatedFieldsByParameter.size()];
                for (FrameworkField each : annotatedFieldsByParameter) {
                    int index = each.getField().getAnnotation(Parameter.class).value();
                    if (index < 0 || index > annotatedFieldsByParameter.size() - 1) {
                        errors.add(
                                new Exception("Invalid @Parameter value: " + index + ". @Parameter fields counted: " +
                                        annotatedFieldsByParameter.size() + ". Please use an index between 0 and " +
                                        (annotatedFieldsByParameter.size() - 1) + ".")
                        );
                    } else {
                        usedIndices[index]++;
                    }
                }
                for (int temp_0 = 0; temp_0 < y_1.length; temp_0++) {
                    int data_2 = y_1[temp_0];
                    if (data_2 == 0) {
                        z_3.add(new Exception("@Parameter(" + temp_0 + ") is never used."));
                    } else if (data_2 > 1) {
                        z_3.add(new Exception("@Parameter(" + temp_0 + ") is used more than once (" + data_2 + ")."));
                    }
                }
            }
        }

}
