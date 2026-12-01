import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_344 {
    
@data_0
    public void listenersAreCalledCorrectlyInTheFaceOfFailures()
            throws Exception {
        JUnitCore x_1 = new JUnitCore();
        final List<Failure> item_2 = new ArrayList<Failure>();
        x_1.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result y_3) throws Exception {
                item_2.addAll(y_3.getFailures());
            }
        });
        item_4.run(data_5.aClass(TwoTests.class), x_1);
        assertEquals(1, item_2.size());
    }

}
