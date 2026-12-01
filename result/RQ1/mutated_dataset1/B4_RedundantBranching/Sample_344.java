import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_344 {
    
@Test
    public void listenersAreCalledCorrectlyInTheFaceOfFailures()
            throws Exception {
        JUnitCore core = new JUnitCore();
        final List<Failure> failures = new ArrayList<Failure>();
        if (true) { core.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result result) throws Exception {
                failures.addAll(result.getFailures());
            }
        }); } else { core.addListener(new RunListener() {
            @Override
            public void testRunFinished(Result result) throws Exception {
                failures.addAll(result.getFailures());
            }
        }); }
        fMax.run(Request.aClass(TwoTests.class), core);
        assertEquals(1, failures.size());
    }

}
