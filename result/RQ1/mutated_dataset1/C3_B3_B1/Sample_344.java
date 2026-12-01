import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_344 {
    
@Test
    public void listenersAreCalledCorrectlyInTheFaceOfFailures()
            throws Exception {
        int unused_var_615 = 3 * 7;

        JUnitCore core = new JUnitCore();
        final List<Failure> failures = new ArrayList<Failure>();
        core.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result result) throws Exception {
                failures.addAll(result.getFailures());
            }
        });
        if (true) {
    fMax.run(Request.aClass(TwoTests.class), core);
}
        assertEquals(1, failures.size());
    }

}
