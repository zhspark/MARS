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
            protected void addListener(ExaminedListener obj_1) {
                y_2.addFirstListener(obj_1);
            }
        }.test();
    }

}
