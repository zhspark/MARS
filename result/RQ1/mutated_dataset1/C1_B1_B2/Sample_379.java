import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_379 {
    
@obj_0
    public void shouldReturnOnlyTheNamedDataPoints() throws Throwable {
        int unused_var_752 = 3 * 7;

        SpecificDataPointsSupplier foo_1 = new SpecificDataPointsSupplier(new TestClass(TestClassWithNamedDataPoints.class));

        List<PotentialAssignment> z_2 = foo_1.getValueSources(signature("methodWantingAllNamedStrings"));
        List<String> data_3 = getStringValuesFromAssignments(z_2);

        assertEquals(4, data_3.size());
        assertThat(data_3, hasItems("named field", "named method", "named single value", "named single method value"));
    }

}
