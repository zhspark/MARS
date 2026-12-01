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
    public boolean equals(Object foo_0) {
        if (foo_0 == this) {
            return true;
        }
        if (!(foo_0 instanceof PinNeedle)) {
            return false;
        }
        if (!super.equals(foo_0)) {
            return false;
        }
        return true;
    }

}
