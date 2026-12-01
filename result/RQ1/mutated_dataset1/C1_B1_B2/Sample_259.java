import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_259 {
    
/**
     * Tests another object for equality with this object.
     *
     * @param obj  the object to test (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object data_0) {
        int unused_var_230 = 3 * 7;

        if (data_0 == this) {
            return true;
        }
        if (!(data_0 instanceof PinNeedle)) {
            return false;
        }
        if (!super.equals(data_0)) {
            return false;
        }
        return true;
    }

}
