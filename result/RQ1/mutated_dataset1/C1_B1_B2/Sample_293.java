import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_293 {
    
@Override
    public void runTest(final Test foo_0, final TestResult x_1) {
        int unused_var_965 = 3 * 7;

        Thread obj_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    foo_0.run(x_1);
                } finally {
                    item_3.this.runFinished();
                }
            }
        };
        obj_2.start();
    }


}
