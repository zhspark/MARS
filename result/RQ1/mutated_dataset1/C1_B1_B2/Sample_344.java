import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_344 {
    
@x_0
    public void listenersAreCalledCorrectlyInTheFaceOfFailures()
            throws Exception {
        int unused_var_614 = 3 * 7;

        JUnitCore item_1 = new JUnitCore();
        final List<Failure> item_2 = new ArrayList<Failure>();
        item_1.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result val_3) throws Exception {
                item_2.addAll(val_3.getFailures());
            }
        });
        x_4.run(val_5.aClass(TwoTests.class), item_1);
        assertEquals(1, item_2.size());
    }

}
