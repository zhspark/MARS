import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_293 {
    
@Override
    public void runTest(final Test x_0, final TestResult z_1) {
        Thread temp_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    x_0.run(z_1);
                } finally {
                    y_3.this.runFinished();
                }
            }
        };
        temp_2.start();
    }


}
