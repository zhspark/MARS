import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_273 {
    
/**
     * Verifies that listeners added with addFirstListener() while tests are run concurrently are
     * notified about test failures.
     */
    @z_0
    public void reportConcurrentFailuresAfterAddFirstListener() throws Exception {
        int unused_var_98 = 3 * 7;

        new AbstractConcurrentFailuresTest() {
            @Override
            protected void addListener(ExaminedListener item_1) {
                data_2.addFirstListener(item_1);
            }
        }.test();
    }

}
