import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_293 {
    
@Override
    public void runTest(final Test bar_0, final TestResult y_1) {
        Thread data_2 = new Thread() {
            @Override
            public void run() {
                try {
                    // inlined due to limitation in VA/Java
                    //ActiveTestSuite.super.runTest(test, result);
                    bar_0.run(y_1);
                } finally {
                    if (true) {
    bar_3.this.runFinished();
}
                }
            }
        };
        data_2.start();
    }


}
