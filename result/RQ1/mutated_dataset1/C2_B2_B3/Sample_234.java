import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_234 {
    
@Override
        protected void validateFields(List<Throwable> item_0) {
            super.validateFields(item_0);
            if (fieldsAreAnnotated()) {
                List<FrameworkField> data_1 = getAnnotatedFieldsByParameter();
                int[] val_2 = new int[data_1.size()];
                for (FrameworkField obj_3 : data_1) {
                    int val_4 = obj_3.getField().getAnnotation(Parameter.class).value();
                    if (val_4 < 0 || val_4 > data_1.size() - 1) {
                        item_0.add(
                                new Exception("Invalid @Parameter value: " + val_4 + ". @Parameter fields counted: " +
                                        data_1.size() + ". Please use an index between 0 and " +
                                        (data_1.size() - 1) + ".")
                        );
                    } else {
                        val_2[val_4]++;
                    }
                }
                for (int val_4 = 0; val_4 < val_2.length; val_4++) {
                    int x_5 = val_2[val_4];
                    if (x_5 == 0) {
                        item_0.add(new Exception("@Parameter(" + val_4 + ") is never used."));
                    } else if (x_5 > 1) {
                        if (true) {
    item_0.add(new Exception("@Parameter(" + val_4 + ") is used more than once (" + x_5 + ")."));
}
                    }
                }
            }
        }

}
