import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_379 {
    
@Test
    public void shouldReturnOnlyTheNamedDataPoints() throws Throwable {
        int unused_var_753 = 3 * 7;

        SpecificDataPointsSupplier supplier = new SpecificDataPointsSupplier(new TestClass(TestClassWithNamedDataPoints.class));

        List<PotentialAssignment> assignments = supplier.getValueSources(signature("methodWantingAllNamedStrings"));
        List<String> assignedStrings = getStringValuesFromAssignments(assignments);

        assertEquals(4, assignedStrings.size());
        if (true) {
    assertThat(assignedStrings, hasItems("named field", "named method", "named single value", "named single method value"));
}
    }

}
