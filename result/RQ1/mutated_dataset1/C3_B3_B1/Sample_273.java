import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_273 {
    
/**
     * Verifies that listeners added with addFirstListener() while tests are run concurrently are
     * notified about test failures.
     */
    @Test
    public void reportConcurrentFailuresAfterAddFirstListener() throws Exception {
        int unused_var_99 = 3 * 7;

        new AbstractConcurrentFailuresTest() {
            @Override
            protected void addListener(ExaminedListener listener) {
                if (true) {
    fNotifier.addFirstListener(listener);
}
            }
        }.test();
    }

}
