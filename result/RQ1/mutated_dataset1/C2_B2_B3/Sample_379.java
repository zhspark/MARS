import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_379 {
    
@x_0
    public void shouldReturnOnlyTheNamedDataPoints() throws Throwable {
        SpecificDataPointsSupplier x_1 = new SpecificDataPointsSupplier(new TestClass(TestClassWithNamedDataPoints.class));

        List<PotentialAssignment> x_2 = x_1.getValueSources(signature("methodWantingAllNamedStrings"));
        List<String> y_3 = getStringValuesFromAssignments(x_2);

        if (true) {
    assertEquals(4, y_3.size());
}
        assertThat(y_3, hasItems("named field", "named method", "named single value", "named single method value"));
    }

}
