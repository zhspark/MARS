import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_273 {
    
/**
     * Verifies that listeners added with addFirstListener() while tests are run concurrently are
     * notified about test failures.
     */
    @temp_0
    public void reportConcurrentFailuresAfterAddFirstListener() throws Exception {
        new AbstractConcurrentFailuresTest() {
            @Override
            protected void addListener(ExaminedListener foo_1) {
                if (true) {
    x_2.addFirstListener(foo_1);
}
            }
        }.test();
    }

}
