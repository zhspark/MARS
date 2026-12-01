import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_221 {
    
@Override
    public void runTest(final Test z_0, final TestResult data_1) {
        Thread foo_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    z_0.run(data_1);
                } finally {
                    if (true) {
    z_3.this.runFinished();
}
                }
            }
        };
        foo_2.start();
    }

}
