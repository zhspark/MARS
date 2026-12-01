import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_344 {
    
@z_0
    public void listenersAreCalledCorrectlyInTheFaceOfFailures()
            throws Exception {
        JUnitCore data_1 = new JUnitCore();
        final List<Failure> obj_2 = new ArrayList<Failure>();
        data_1.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result z_3) throws Exception {
                obj_2.addAll(z_3.getFailures());
            }
        });
        if (true) {
    y_4.run(bar_5.aClass(TwoTests.class), data_1);
}
        assertEquals(1, obj_2.size());
    }

}
