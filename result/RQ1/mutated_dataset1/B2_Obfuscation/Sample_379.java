import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_379 {
    
@obj_0
    public void shouldReturnOnlyTheNamedDataPoints() throws Throwable {
        SpecificDataPointsSupplier obj_1 = new SpecificDataPointsSupplier(new TestClass(TestClassWithNamedDataPoints.class));

        List<PotentialAssignment> bar_2 = obj_1.getValueSources(signature("methodWantingAllNamedStrings"));
        List<String> temp_3 = getStringValuesFromAssignments(bar_2);

        assertEquals(4, temp_3.size());
        assertThat(temp_3, hasItems("named field", "named method", "named single value", "named single method value"));
    }

}
