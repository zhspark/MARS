import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_221 {
    
@Override
    public void runTest(final Test x_0, final TestResult z_1) {
        Thread foo_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    x_0.run(z_1);
                } finally {
                    foo_3.this.runFinished();
                }
            }
        };
        foo_2.start();
    }

}
