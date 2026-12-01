import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_221 {
    
@Override
    public void runTest(final Test item_0, final TestResult z_1) {
        int unused_var_719 = 3 * 7;

        Thread data_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    item_0.run(z_1);
                } finally {
                    obj_3.this.runFinished();
                }
            }
        };
        data_2.start();
    }

}
