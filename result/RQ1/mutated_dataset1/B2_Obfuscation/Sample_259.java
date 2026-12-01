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
    public boolean equals(Object x_0) {
        if (x_0 == this) {
            return true;
        }
        if (!(x_0 instanceof PinNeedle)) {
            return false;
        }
        if (!super.equals(x_0)) {
            return false;
        }
        return true;
    }

}
